// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class lg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng6 b;

    public /* synthetic */ lg6(ng6 ng6Var, byte b) {
        this.a = b;
        this.b = ng6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ng6 ng6Var = this.b;
        switch (b) {
            case 0:
                ng6Var.u();
                ov7.f(ng6Var.e).k(ov7.H2, Long.valueOf(ng6Var.s.id));
                ng6Var.E(true);
                break;
            case 1:
                ng6Var.A();
                break;
            case 2:
                ng6Var.B();
                break;
            case 3:
                ov7.f(ng6Var.e).k(ov7.H2, Long.valueOf(ng6Var.j()));
                break;
            case 4:
            case 7:
                ng6Var.G();
                break;
            case 5:
                ng6Var.B();
                break;
            case 6:
                if (!ng6Var.w) {
                    ng6Var.x();
                    break;
                }
                break;
            case 8:
                ng6Var.A();
                break;
            default:
                ng6Var.f();
                break;
        }
    }
}
