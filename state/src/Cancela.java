public class Cancela implements OrderState {

    @Override
    public void cancelada(Order ctx) {
        throw new IllegalStateException("La orden ya está cancelada.");
    }

    @Override
    public void pay(Order ctx) {
        System.out.println("La orden está pagada. No es posible cancelarla.");
    }


    @Override
    public void ship(Order ctx) {
        System.out.println("La orden ya está enviada. No es posible cancelarla");
        
    }
    
}
