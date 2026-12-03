// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class g27 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m27 b;
    public final /* synthetic */ tl8 c;

    public /* synthetic */ g27(m27 m27Var, tl8 tl8Var, byte b) {
        this.a = b;
        this.b = m27Var;
        this.c = tl8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tl8 tl8Var = this.c;
        m27 m27Var = this.b;
        switch (b) {
            case 0:
                m27Var.p.T(m27Var.f0(tl8Var));
                m27Var.l.w(tl8Var.q().a(17) ? tl8Var.y0() : wxb.a);
                break;
            default:
                m27Var.p.T(m27Var.f0(tl8Var));
                break;
        }
    }
}
