// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
