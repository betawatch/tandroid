// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ox3 b;

    public /* synthetic */ nx3(ox3 ox3Var, byte b) {
        this.a = b;
        this.b = ox3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ox3 ox3Var = this.b;
        switch (b) {
            case 0:
                if (ox3Var.O > 0) {
                    ox3Var.dualToggleShape();
                    try {
                        ox3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                ox3Var.focusToPoint((int) ox3Var.M, (int) ox3Var.N);
                break;
        }
    }
}
