// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa9 b;

    public /* synthetic */ oa9(sa9 sa9Var, byte b) {
        this.a = b;
        this.b = sa9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sa9 sa9Var = this.b;
        switch (b) {
            case 0:
                if (sa9Var.h == null && sa9Var.d != null && !sa9Var.isFinished && sa9Var.getParentActivity() != null) {
                    sa9Var.g0(sa9Var.d.H0(), 0.0f, true);
                    sa9Var.h.setVisibility(4);
                    n14 n14Var = sa9Var.y;
                    if (n14Var != null) {
                        n14Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                n14 n14Var2 = sa9Var.y;
                if (n14Var2 != null) {
                    n14Var2.invalidate();
                }
                sa9Var.n0();
                break;
            default:
                sa9Var.l0();
                break;
        }
    }
}
