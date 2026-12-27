// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class oy3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ py3 b;

    public /* synthetic */ oy3(py3 py3Var, byte b) {
        this.a = b;
        this.b = py3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        py3 py3Var = this.b;
        switch (b) {
            case 0:
                if (py3Var.O > 0) {
                    py3Var.dualToggleShape();
                    try {
                        py3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                py3Var.focusToPoint((int) py3Var.M, (int) py3Var.N);
                break;
        }
    }
}
