// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class bv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv3 b;

    public /* synthetic */ bv3(cv3 cv3Var, byte b) {
        this.a = b;
        this.b = cv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cv3 cv3Var = this.b;
        switch (b) {
            case 0:
                if (cv3Var.L > 0) {
                    cv3Var.dualToggleShape();
                    try {
                        cv3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                cv3Var.focusToPoint((int) cv3Var.J, (int) cv3Var.K);
                break;
        }
    }
}
