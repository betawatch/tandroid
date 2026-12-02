// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l49 b;

    public /* synthetic */ h49(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                if (l49Var.h == null && l49Var.d != null && !l49Var.isFinished && l49Var.getParentActivity() != null) {
                    l49Var.g0(l49Var.d.H0(), 0.0f, true);
                    l49Var.h.setVisibility(4);
                    vz3 vz3Var = l49Var.y;
                    if (vz3Var != null) {
                        vz3Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                vz3 vz3Var2 = l49Var.y;
                if (vz3Var2 != null) {
                    vz3Var2.invalidate();
                }
                l49Var.n0();
                break;
            default:
                l49Var.l0();
                break;
        }
    }
}
