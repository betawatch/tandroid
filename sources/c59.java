// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class c59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i59 b;

    public /* synthetic */ c59(i59 i59Var, byte b) {
        this.a = b;
        this.b = i59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i59 i59Var = this.b;
        switch (b) {
            case 0:
                i59Var.e0 = true;
                break;
            case 1:
                i59Var.x();
                break;
            default:
                if (!i59Var.k0) {
                    c07 c07Var = i59Var.J;
                    c07Var.getClass();
                    c07Var.c(i59Var);
                    break;
                }
                break;
        }
    }
}
