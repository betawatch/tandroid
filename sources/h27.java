// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class h27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n27 b;
    public final /* synthetic */ ul8 c;

    public /* synthetic */ h27(n27 n27Var, ul8 ul8Var, byte b) {
        this.a = b;
        this.b = n27Var;
        this.c = ul8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ul8 ul8Var = this.c;
        n27 n27Var = this.b;
        switch (b) {
            case 0:
                n27Var.p.T(n27Var.f0(ul8Var));
                n27Var.l.w(ul8Var.q().a(17) ? ul8Var.y0() : xxb.a);
                break;
            default:
                n27Var.p.T(n27Var.f0(ul8Var));
                break;
        }
    }
}
