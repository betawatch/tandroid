// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h39 b;

    public /* synthetic */ b39(h39 h39Var, byte b) {
        this.a = b;
        this.b = h39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h39 h39Var = this.b;
        switch (b) {
            case 0:
                if (h39Var.h == null && h39Var.d != null && !h39Var.isFinished && h39Var.getParentActivity() != null) {
                    h39Var.f0(h39Var.d.H0(), 0.0f, true);
                    h39Var.h.setVisibility(4);
                    zy3 zy3Var = h39Var.y;
                    if (zy3Var != null) {
                        zy3Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                zy3 zy3Var2 = h39Var.y;
                if (zy3Var2 != null) {
                    zy3Var2.invalidate();
                }
                h39Var.m0();
                break;
            default:
                h39Var.k0();
                break;
        }
    }
}
