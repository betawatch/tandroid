// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ng6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pg6 b;

    public /* synthetic */ ng6(pg6 pg6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                pg6Var.u();
                rv7.f(pg6Var.e).k(rv7.H2, Long.valueOf(pg6Var.s.id));
                pg6Var.E(true);
                break;
            case 1:
                pg6Var.A();
                break;
            case 2:
                pg6Var.B();
                break;
            case 3:
                rv7.f(pg6Var.e).k(rv7.H2, Long.valueOf(pg6Var.j()));
                break;
            case 4:
            case 7:
                pg6Var.G();
                break;
            case 5:
                pg6Var.B();
                break;
            case 6:
                if (!pg6Var.w) {
                    pg6Var.x();
                    break;
                }
                break;
            case 8:
                pg6Var.A();
                break;
            default:
                pg6Var.f();
                break;
        }
    }
}
