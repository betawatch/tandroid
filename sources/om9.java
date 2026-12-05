// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class om9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm9 b;

    public /* synthetic */ om9(tm9 tm9Var, byte b) {
        this.a = b;
        this.b = tm9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tm9 tm9Var = this.b;
        switch (b) {
            case 0:
                rp9 rp9Var = tm9Var.M2;
                if (rp9Var != null && tm9Var.g2 != null) {
                    tm9Var.N2 = true;
                    rp9Var.b().a.m(false);
                    try {
                        tm9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((do9) tm9Var.g2).a(tm9Var, tm9Var.M2, true);
                    break;
                }
                break;
            case 1:
                tm9Var.L();
                break;
            default:
                tm9Var.Q();
                break;
        }
    }
}
