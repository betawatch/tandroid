// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class es9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs9 b;

    public /* synthetic */ es9(gs9 gs9Var, byte b) {
        this.a = b;
        this.b = gs9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gs9 gs9Var = this.b;
        switch (b) {
            case 0:
                gs9Var.g(false);
                break;
            default:
                ds7.f(gs9Var.c).k(ds7.h5, new Object[0]);
                break;
        }
    }
}
