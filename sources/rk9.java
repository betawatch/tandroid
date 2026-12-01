// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk9 b;

    public /* synthetic */ rk9(wk9 wk9Var, byte b) {
        this.a = b;
        this.b = wk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wk9 wk9Var = this.b;
        switch (b) {
            case 0:
                vn9 vn9Var = wk9Var.M2;
                if (vn9Var != null && wk9Var.g2 != null) {
                    wk9Var.N2 = true;
                    vn9Var.b().a.n(false);
                    try {
                        wk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((gm9) wk9Var.g2).a(wk9Var, wk9Var.M2, true);
                    break;
                }
                break;
            case 1:
                wk9Var.K();
                break;
            default:
                wk9Var.P();
                break;
        }
    }
}
