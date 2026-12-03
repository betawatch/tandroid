// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class f19 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l19 b;

    public /* synthetic */ f19(l19 l19Var, byte b) {
        this.a = b;
        this.b = l19Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l19 l19Var = this.b;
        switch (b) {
            case 0:
                l19Var.e0 = true;
                break;
            case 1:
                l19Var.t();
                break;
            default:
                if (!l19Var.k0) {
                    sx6 sx6Var = l19Var.J;
                    sx6Var.getClass();
                    sx6Var.t(l19Var);
                    break;
                }
                break;
        }
    }
}
