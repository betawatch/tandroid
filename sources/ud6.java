// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ud6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd6 b;

    public /* synthetic */ ud6(wd6 wd6Var, byte b) {
        this.a = b;
        this.b = wd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wd6 wd6Var = this.b;
        switch (b) {
            case 0:
                wd6Var.u();
                ds7.f(wd6Var.e).k(ds7.F2, Long.valueOf(wd6Var.s.id));
                wd6Var.E(true);
                break;
            case 1:
                wd6Var.A();
                break;
            case 2:
                wd6Var.B();
                break;
            case 3:
                ds7.f(wd6Var.e).k(ds7.F2, Long.valueOf(wd6Var.j()));
                break;
            case 4:
            case 7:
                wd6Var.G();
                break;
            case 5:
                wd6Var.B();
                break;
            case 6:
                if (!wd6Var.w) {
                    wd6Var.x();
                    break;
                }
                break;
            case 8:
                wd6Var.A();
                break;
            default:
                wd6Var.f();
                break;
        }
    }
}
