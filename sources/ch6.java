// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class ch6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eh6 b;

    public /* synthetic */ ch6(eh6 eh6Var, byte b) {
        this.a = b;
        this.b = eh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eh6 eh6Var = this.b;
        switch (b) {
            case 0:
                eh6Var.u();
                xw7.f(eh6Var.e).k(xw7.H2, Long.valueOf(eh6Var.s.id));
                eh6Var.E(true);
                break;
            case 1:
                eh6Var.A();
                break;
            case 2:
                eh6Var.B();
                break;
            case 3:
                xw7.f(eh6Var.e).k(xw7.H2, Long.valueOf(eh6Var.j()));
                break;
            case 4:
            case 7:
                eh6Var.G();
                break;
            case 5:
                eh6Var.B();
                break;
            case 6:
                if (!eh6Var.w) {
                    eh6Var.x();
                    break;
                }
                break;
            case 8:
                eh6Var.A();
                break;
            default:
                eh6Var.f();
                break;
        }
    }
}
