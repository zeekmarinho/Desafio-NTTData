package Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    private final WebClient.Builder webClientBuilder;

    @Autowired
    public PedidoController(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @GetMapping("/produtos-disponiveis")
    public Flux<String> listarProdutosDisponiveis() {
        // Chamada para o microserviço de Catálogo de Produtos via Eureka
        // O nome 'CATALOGO-PRODUTOS' é o nome do serviço registrado no Eureka
        return webClientBuilder.baseUrl("http://CATALOGO-PRODUTOS")
                .build()
                .get()
                .uri("/produtos")
                .retrieve()
                .bodyToFlux(String.class); // Retorna a resposta como string
    }

    @PostMapping("/simular")
    public String simularPedido(@RequestBody List<Long> produtoIds) {
        // Lógica de simulação de pedido (sem persistência)
        // Poderia fazer mais chamadas para buscar os detalhes dos produtos
        return "Simulando pedido com os seguintes produtos: " + produtoIds;
    }
}
