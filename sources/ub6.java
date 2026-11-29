// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class ub6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wb6 b;

    public /* synthetic */ ub6(wb6 wb6Var, byte b) {
        this.a = b;
        this.b = wb6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                wb6Var.u();
                op7.f(wb6Var.e).k(op7.F2, Long.valueOf(wb6Var.s.id));
                wb6Var.E(true);
                break;
            case 1:
                wb6Var.A();
                break;
            case 2:
                wb6Var.B();
                break;
            case 3:
                op7.f(wb6Var.e).k(op7.F2, Long.valueOf(wb6Var.j()));
                break;
            case 4:
            case 7:
                wb6Var.G();
                break;
            case 5:
                wb6Var.B();
                break;
            case 6:
                if (!wb6Var.w) {
                    wb6Var.x();
                    break;
                }
                break;
            case 8:
                wb6Var.A();
                break;
            default:
                wb6Var.f();
                break;
        }
    }
}
