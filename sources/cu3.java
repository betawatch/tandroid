// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class cu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ du3 b;

    public /* synthetic */ cu3(du3 du3Var, byte b) {
        this.a = b;
        this.b = du3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        du3 du3Var = this.b;
        switch (b) {
            case 0:
                if (du3Var.L > 0) {
                    du3Var.dualToggleShape();
                    try {
                        du3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                du3Var.focusToPoint((int) du3Var.J, (int) du3Var.K);
                break;
        }
    }
}
