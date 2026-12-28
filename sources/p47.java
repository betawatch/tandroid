// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class p47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v47 b;
    public final /* synthetic */ ap8 c;

    public /* synthetic */ p47(v47 v47Var, ap8 ap8Var, byte b) {
        this.a = b;
        this.b = v47Var;
        this.c = ap8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ap8 ap8Var = this.c;
        v47 v47Var = this.b;
        switch (b) {
            case 0:
                v47Var.p.J(v47Var.f0(ap8Var));
                v47Var.l.I(ap8Var.q().a(17) ? ap8Var.y0() : cne.a);
                break;
            default:
                v47Var.p.J(v47Var.f0(ap8Var));
                break;
        }
    }
}
