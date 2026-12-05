// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class du3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eu3 b;

    public /* synthetic */ du3(eu3 eu3Var, byte b) {
        this.a = b;
        this.b = eu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        eu3 eu3Var = this.b;
        switch (b) {
            case 0:
                if (eu3Var.L > 0) {
                    eu3Var.dualToggleShape();
                    try {
                        eu3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                eu3Var.focusToPoint((int) eu3Var.J, (int) eu3Var.K);
                break;
        }
    }
}
