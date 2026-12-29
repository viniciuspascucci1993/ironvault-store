package com.ironvault.store.order.application;

import com.ironvault.store.order.domain.port.in.CreateOrderUseCase.ItemInput;
import com.ironvault.store.order.domain.port.out.OrderItemRepositoryPort;
import com.ironvault.store.order.domain.port.out.OrderRepositoryPort;
import com.ironvault.store.product.domain.port.in.GetProductByIdUseCase;
import com.ironvault.store.product.domain.port.out.ProductVariantRepositoryPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;

class CreateOrderServiceTest {

    private final OrderRepositoryPort orders = mock(OrderRepositoryPort.class);
    private final CreateOrderService service = new CreateOrderService(
            orders,
            mock(OrderItemRepositoryPort.class),
            mock(ProductVariantRepositoryPort.class),
            mock(GetProductByIdUseCase.class));

    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void recusaQuantidadeMenorQueUm(int quantidade) {
        assertThatThrownBy(() -> criarPedido(List.of(new ItemInput(UUID.randomUUID(), quantidade))))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Quantity must be at least 1");
        verifyNoInteractions(orders);
    }

    @Test
    void recusaPedidoSemItens() {
        assertThatThrownBy(() -> criarPedido(List.of()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("at least one item");
        verifyNoInteractions(orders);
    }

    private void criarPedido(List<ItemInput> itens) {
        service.execute(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID(), itens);
    }
}
