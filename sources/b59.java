// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class b59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h59 b;

    public /* synthetic */ b59(h59 h59Var, byte b) {
        this.a = b;
        this.b = h59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h59 h59Var = this.b;
        switch (b) {
            case 0:
                h59Var.e0 = true;
                break;
            case 1:
                h59Var.x();
                break;
            default:
                if (!h59Var.k0) {
                    b07 b07Var = h59Var.J;
                    b07Var.getClass();
                    b07Var.c(h59Var);
                    break;
                }
                break;
        }
    }
}
