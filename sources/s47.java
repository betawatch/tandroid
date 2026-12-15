// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class s47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x47 b;
    public final /* synthetic */ lp8 c;

    public /* synthetic */ s47(x47 x47Var, lp8 lp8Var, byte b) {
        this.a = b;
        this.b = x47Var;
        this.c = lp8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lp8 lp8Var = this.c;
        x47 x47Var = this.b;
        switch (b) {
            case 0:
                x47Var.p.S(x47Var.f0(lp8Var));
                x47Var.l.w(lp8Var.q().a(17) ? lp8Var.y0() : l2c.a);
                break;
            default:
                x47Var.p.S(x47Var.f0(lp8Var));
                break;
        }
    }
}
