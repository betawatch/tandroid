// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class av3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bv3 b;

    public /* synthetic */ av3(bv3 bv3Var, byte b) {
        this.a = b;
        this.b = bv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bv3 bv3Var = this.b;
        switch (b) {
            case 0:
                if (bv3Var.L > 0) {
                    bv3Var.dualToggleShape();
                    try {
                        bv3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                bv3Var.focusToPoint((int) bv3Var.J, (int) bv3Var.K);
                break;
        }
    }
}
