// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class tn9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn9 b;

    public /* synthetic */ tn9(yn9 yn9Var, byte b) {
        this.a = b;
        this.b = yn9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yn9 yn9Var = this.b;
        switch (b) {
            case 0:
                xq9 xq9Var = yn9Var.M2;
                if (xq9Var != null && yn9Var.g2 != null) {
                    yn9Var.N2 = true;
                    xq9Var.b().a.n(false);
                    try {
                        yn9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((ip9) yn9Var.g2).a(yn9Var, yn9Var.M2, true);
                    break;
                }
                break;
            case 1:
                yn9Var.L();
                break;
            default:
                yn9Var.Q();
                break;
        }
    }
}
