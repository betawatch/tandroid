// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
