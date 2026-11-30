// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ns3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ os3 b;

    public /* synthetic */ ns3(os3 os3Var, byte b) {
        this.a = b;
        this.b = os3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        os3 os3Var = this.b;
        switch (b) {
            case 0:
                if (os3Var.L > 0) {
                    os3Var.dualToggleShape();
                    try {
                        os3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                os3Var.focusToPoint((int) os3Var.J, (int) os3Var.K);
                break;
        }
    }
}
