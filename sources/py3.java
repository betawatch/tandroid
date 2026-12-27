// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class py3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy3 b;

    public /* synthetic */ py3(qy3 qy3Var, byte b) {
        this.a = b;
        this.b = qy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qy3 qy3Var = this.b;
        switch (b) {
            case 0:
                if (qy3Var.O > 0) {
                    qy3Var.dualToggleShape();
                    try {
                        qy3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                qy3Var.focusToPoint((int) qy3Var.M, (int) qy3Var.N);
                break;
        }
    }
}
