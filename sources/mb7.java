// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class mb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sb7 b;
    public final /* synthetic */ kx8 c;

    public /* synthetic */ mb7(sb7 sb7Var, kx8 kx8Var, byte b) {
        this.a = b;
        this.b = sb7Var;
        this.c = kx8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kx8 kx8Var = this.c;
        sb7 sb7Var = this.b;
        switch (b) {
            case 0:
                sb7Var.p.I(sb7Var.f0(kx8Var));
                sb7Var.l.w(kx8Var.q().a(17) ? kx8Var.y0() : awd.a);
                break;
            default:
                sb7Var.p.I(sb7Var.f0(kx8Var));
                break;
        }
    }
}
