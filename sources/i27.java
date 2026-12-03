// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class i27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o27 b;
    public final /* synthetic */ ul8 c;

    public /* synthetic */ i27(o27 o27Var, ul8 ul8Var, byte b) {
        this.a = b;
        this.b = o27Var;
        this.c = ul8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ul8 ul8Var = this.c;
        o27 o27Var = this.b;
        switch (b) {
            case 0:
                o27Var.p.T(o27Var.f0(ul8Var));
                o27Var.l.w(ul8Var.q().a(17) ? ul8Var.y0() : wxb.a);
                break;
            default:
                o27Var.p.T(o27Var.f0(ul8Var));
                break;
        }
    }
}
