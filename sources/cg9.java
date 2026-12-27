// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig9 b;

    public /* synthetic */ cg9(ig9 ig9Var, byte b) {
        this.a = b;
        this.b = ig9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ig9 ig9Var = this.b;
        switch (b) {
            case 0:
                if (ig9Var.h == null && ig9Var.d != null && !ig9Var.isFinished && ig9Var.getParentActivity() != null) {
                    ig9Var.o0(ig9Var.d.H0(), 0.0f, true);
                    ig9Var.h.setVisibility(4);
                    j54 j54Var = ig9Var.y;
                    if (j54Var != null) {
                        j54Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                j54 j54Var2 = ig9Var.y;
                if (j54Var2 != null) {
                    j54Var2.invalidate();
                }
                ig9Var.v0();
                break;
            default:
                ig9Var.t0();
                break;
        }
    }
}
