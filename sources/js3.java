// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class js3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ks3 b;

    public /* synthetic */ js3(ks3 ks3Var, byte b) {
        this.a = b;
        this.b = ks3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ks3 ks3Var = this.b;
        switch (b) {
            case 0:
                if (ks3Var.L > 0) {
                    ks3Var.dualToggleShape();
                    try {
                        ks3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                ks3Var.focusToPoint((int) ks3Var.J, (int) ks3Var.K);
                break;
        }
    }
}
