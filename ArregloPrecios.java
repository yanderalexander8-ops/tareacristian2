public class ArregloPrecios {
    public static void main(String[] args) {

        // Declarar arreglo de números (precios)
        double[] precios = {1.50, 2.00, 3.75, 4.25};

        System.out.println("Precios de productos:");

        for (int i = 0; i < precios.length; i++) {
            System.out.println(precios[i]);
        }

        System.out.println("Precio del primer producto: " + precios[0]);
    }
}
