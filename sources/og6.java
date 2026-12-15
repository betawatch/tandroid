// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class og6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg6 b;

    public /* synthetic */ og6(qg6 qg6Var, byte b) {
        this.a = b;
        this.b = qg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qg6 qg6Var = this.b;
        switch (b) {
            case 0:
                qg6Var.u();
                sv7.f(qg6Var.e).k(sv7.H2, Long.valueOf(qg6Var.s.id));
                qg6Var.E(true);
                break;
            case 1:
                qg6Var.A();
                break;
            case 2:
                qg6Var.B();
                break;
            case 3:
                sv7.f(qg6Var.e).k(sv7.H2, Long.valueOf(qg6Var.j()));
                break;
            case 4:
            case 7:
                qg6Var.G();
                break;
            case 5:
                qg6Var.B();
                break;
            case 6:
                if (!qg6Var.w) {
                    qg6Var.x();
                    break;
                }
                break;
            case 8:
                qg6Var.A();
                break;
            default:
                qg6Var.f();
                break;
        }
    }
}
