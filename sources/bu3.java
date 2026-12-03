// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class bu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu3 b;

    public /* synthetic */ bu3(cu3 cu3Var, byte b) {
        this.a = b;
        this.b = cu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cu3 cu3Var = this.b;
        switch (b) {
            case 0:
                if (cu3Var.L > 0) {
                    cu3Var.dualToggleShape();
                    try {
                        cu3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                cu3Var.focusToPoint((int) cu3Var.J, (int) cu3Var.K);
                break;
        }
    }
}
