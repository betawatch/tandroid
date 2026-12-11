// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class ju3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku3 b;

    public /* synthetic */ ju3(ku3 ku3Var, byte b) {
        this.a = b;
        this.b = ku3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ku3 ku3Var = this.b;
        switch (b) {
            case 0:
                if (ku3Var.L > 0) {
                    ku3Var.dualToggleShape();
                    try {
                        ku3Var.performHapticFeedback(0, 1);
                        break;
                    } catch (Exception unused) {
                        return;
                    }
                }
                break;
            default:
                ku3Var.focusToPoint((int) ku3Var.J, (int) ku3Var.K);
                break;
        }
    }
}
