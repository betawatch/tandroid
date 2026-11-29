// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class it3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt3 b;

    public /* synthetic */ it3(jt3 jt3Var, byte b) {
        this.a = b;
        this.b = jt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt3 jt3Var = this.b;
        switch (b) {
            case 0:
                if (jt3Var.L > 0) {
                    jt3Var.dualToggleShape();
                    try {
                        jt3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                jt3Var.focusToPoint((int) jt3Var.J, (int) jt3Var.K);
                break;
        }
    }
}
