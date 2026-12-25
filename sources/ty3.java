// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class ty3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uy3 b;

    public /* synthetic */ ty3(uy3 uy3Var, byte b) {
        this.a = b;
        this.b = uy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy3 uy3Var = this.b;
        switch (b) {
            case 0:
                if (uy3Var.O > 0) {
                    uy3Var.dualToggleShape();
                    try {
                        uy3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                uy3Var.focusToPoint((int) uy3Var.M, (int) uy3Var.N);
                break;
        }
    }
}
