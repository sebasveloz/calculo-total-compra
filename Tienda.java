public class Tienda {

   
    public static double calcularTotal(double precio, int cantidad) {
        
        double total = precio * cantidad; 
        
        return total; 
    }

    public static void main(String[] args) {

        double precio = 15;
        int cantidad = 8;

        double resultado = calcularTotal(precio, cantidad); 

        System.out.println("El total de la compra es: " + resultado + " dolares");
    }
}