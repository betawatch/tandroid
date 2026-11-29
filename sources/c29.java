// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i29 b;

    public /* synthetic */ c29(i29 i29Var, byte b) {
        this.a = b;
        this.b = i29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i29 i29Var = this.b;
        switch (b) {
            case 0:
                if (i29Var.h == null && i29Var.d != null && !i29Var.isFinished && i29Var.getParentActivity() != null) {
                    i29Var.g0(i29Var.d.H0(), 0.0f, true);
                    i29Var.h.setVisibility(4);
                    sz3 sz3Var = i29Var.y;
                    if (sz3Var != null) {
                        sz3Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                sz3 sz3Var2 = i29Var.y;
                if (sz3Var2 != null) {
                    sz3Var2.invalidate();
                }
                i29Var.n0();
                break;
            default:
                i29Var.l0();
                break;
        }
    }
}
