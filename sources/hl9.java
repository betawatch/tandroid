// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ml9 b;

    public /* synthetic */ hl9(ml9 ml9Var, byte b) {
        this.a = b;
        this.b = ml9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ml9 ml9Var = this.b;
        switch (b) {
            case 0:
                lo9 lo9Var = ml9Var.M2;
                if (lo9Var != null && ml9Var.g2 != null) {
                    ml9Var.N2 = true;
                    lo9Var.b().a.m(false);
                    try {
                        ml9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((wm9) ml9Var.g2).a(ml9Var, ml9Var.M2, true);
                    break;
                }
                break;
            case 1:
                ml9Var.L();
                break;
            default:
                ml9Var.Q();
                break;
        }
    }
}
