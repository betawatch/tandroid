// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j49 b;

    public /* synthetic */ e49(j49 j49Var, byte b) {
        this.a = b;
        this.b = j49Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j49 j49Var = this.b;
        switch (b) {
            case 0:
                if (j49Var.h == null && j49Var.d != null && !j49Var.isFinished && j49Var.getParentActivity() != null) {
                    j49Var.f0(j49Var.d.H0(), 0.0f, true);
                    j49Var.h.setVisibility(4);
                    wz3 wz3Var = j49Var.y;
                    if (wz3Var != null) {
                        wz3Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                wz3 wz3Var2 = j49Var.y;
                if (wz3Var2 != null) {
                    wz3Var2.invalidate();
                }
                j49Var.m0();
                break;
            default:
                j49Var.k0();
                break;
        }
    }
}
