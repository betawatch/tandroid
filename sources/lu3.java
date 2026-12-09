// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class lu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu3 b;

    public /* synthetic */ lu3(mu3 mu3Var, byte b) {
        this.a = b;
        this.b = mu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mu3 mu3Var = this.b;
        switch (b) {
            case 0:
                if (mu3Var.L > 0) {
                    mu3Var.dualToggleShape();
                    try {
                        mu3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                mu3Var.focusToPoint((int) mu3Var.J, (int) mu3Var.K);
                break;
        }
    }
}
