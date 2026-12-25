// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class an6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn6 b;

    public /* synthetic */ an6(cn6 cn6Var, byte b) {
        this.a = b;
        this.b = cn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cn6 cn6Var = this.b;
        switch (b) {
            case 0:
                cn6Var.u();
                v28.f(cn6Var.e).k(v28.H2, Long.valueOf(cn6Var.s.id));
                cn6Var.E(true);
                break;
            case 1:
                cn6Var.A();
                break;
            case 2:
                cn6Var.B();
                break;
            case 3:
                v28.f(cn6Var.e).k(v28.H2, Long.valueOf(cn6Var.j()));
                break;
            case 4:
            case 7:
                cn6Var.G();
                break;
            case 5:
                cn6Var.B();
                break;
            case 6:
                if (!cn6Var.w) {
                    cn6Var.x();
                    break;
                }
                break;
            case 8:
                cn6Var.A();
                break;
            default:
                cn6Var.f();
                break;
        }
    }
}
