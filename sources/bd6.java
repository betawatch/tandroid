// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class bd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd6 b;

    public /* synthetic */ bd6(dd6 dd6Var, byte b) {
        this.a = b;
        this.b = dd6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dd6 dd6Var = this.b;
        switch (b) {
            case 0:
                dd6Var.u();
                nr7.f(dd6Var.e).k(nr7.F2, Long.valueOf(dd6Var.s.id));
                dd6Var.E(true);
                break;
            case 1:
                dd6Var.A();
                break;
            case 2:
                dd6Var.B();
                break;
            case 3:
                nr7.f(dd6Var.e).k(nr7.F2, Long.valueOf(dd6Var.j()));
                break;
            case 4:
            case 7:
                dd6Var.G();
                break;
            case 5:
                dd6Var.B();
                break;
            case 6:
                if (!dd6Var.w) {
                    dd6Var.x();
                    break;
                }
                break;
            case 8:
                dd6Var.A();
                break;
            default:
                dd6Var.f();
                break;
        }
    }
}
