// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi9 b;

    public /* synthetic */ lh9(xi9 xi9Var, byte b) {
        this.a = b;
        this.b = xi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi9 xi9Var = this.b;
        switch (b) {
            case 0:
                oi9 oi9Var = xi9Var.e;
                if (oi9Var != null) {
                    oi9Var.s(xi9Var.K);
                    break;
                }
                break;
            case 1:
                xi9Var.e.t(ni9.a);
                break;
            case 2:
                xi9Var.e.t(ni9.b);
                break;
            default:
                xi9Var.e.t(ni9.c);
                break;
        }
    }
}
