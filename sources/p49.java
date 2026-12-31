// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class p49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t49 b;

    public /* synthetic */ p49(t49 t49Var, byte b) {
        this.a = b;
        this.b = t49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t49 t49Var = this.b;
        switch (b) {
            case 0:
                if (t49Var.h == null && t49Var.d != null && !t49Var.isFinished && t49Var.getParentActivity() != null) {
                    t49Var.n0(t49Var.d.H0(), 0.0f, true);
                    t49Var.h.setVisibility(4);
                    n04 n04Var = t49Var.y;
                    if (n04Var != null) {
                        n04Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                n04 n04Var2 = t49Var.y;
                if (n04Var2 != null) {
                    n04Var2.invalidate();
                }
                t49Var.u0();
                break;
            default:
                t49Var.s0();
                break;
        }
    }
}
