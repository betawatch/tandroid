// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ it3 b;

    public /* synthetic */ ht3(it3 it3Var, byte b) {
        this.a = b;
        this.b = it3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        it3 it3Var = this.b;
        switch (b) {
            case 0:
                if (it3Var.L > 0) {
                    it3Var.dualToggleShape();
                    try {
                        it3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                it3Var.focusToPoint((int) it3Var.J, (int) it3Var.K);
                break;
        }
    }
}
