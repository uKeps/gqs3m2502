package calculadora;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class CalculadoraTest {
    private Calculadora calculadora;

    @Before
    public void setUp(){
        // Arrange - Preparar
        calculadora = new Calculadora();
    }
    @Test
    public void deveSomar(){
        // Action - Agir
        int resultado = calculadora.somar(5,3);

        // Assert - Verificacao
        assertEquals(8, resultado);
    }

    @Test
    public void deveSubtrair(){
        // Action - Agir
        int resultado = calculadora.subtrair(5,3);

        // Assert - Verificacao
        assertEquals(2, resultado);
    }

    @Test
    public void deveMultiplicar(){
        // Action - Agir
        int resultado = calculadora.multiplicar(5,3);

        // Assert - Verificacao
        assertEquals(15, resultado);
    }

    @Test
    public void deveDividir(){
        // Action - Agir
        int resultado = calculadora.dividir(15,3);

        // Assert - Verificacao
        assertEquals(5, resultado);
    }

    @Test
    public void deveFatorar(){
        // Action - Agir
        int resultado = calculadora.fatorial(5);

        // Assert - Verificacao
        assertEquals(120, resultado);
    }
}
