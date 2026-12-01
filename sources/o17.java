// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class o17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u17 b;
    public final /* synthetic */ cl8 c;

    public /* synthetic */ o17(u17 u17Var, cl8 cl8Var, byte b) {
        this.a = b;
        this.b = u17Var;
        this.c = cl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cl8 cl8Var = this.c;
        u17 u17Var = this.b;
        switch (b) {
            case 0:
                u17Var.p.U(u17Var.f0(cl8Var));
                u17Var.l.w(cl8Var.q().a(17) ? cl8Var.y0() : cxb.a);
                break;
            default:
                u17Var.p.U(u17Var.f0(cl8Var));
                break;
        }
    }
}
