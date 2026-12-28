// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ov3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pv3 b;

    public /* synthetic */ ov3(pv3 pv3Var, byte b) {
        this.a = b;
        this.b = pv3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pv3 pv3Var = this.b;
        switch (b) {
            case 0:
                if (pv3Var.O > 0) {
                    pv3Var.dualToggleShape();
                    try {
                        pv3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                pv3Var.focusToPoint((int) pv3Var.M, (int) pv3Var.N);
                break;
        }
    }
}
