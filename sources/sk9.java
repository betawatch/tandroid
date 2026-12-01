// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class sk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk9 b;

    public /* synthetic */ sk9(xk9 xk9Var, byte b) {
        this.a = b;
        this.b = xk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk9 xk9Var = this.b;
        switch (b) {
            case 0:
                wn9 wn9Var = xk9Var.M2;
                if (wn9Var != null && xk9Var.g2 != null) {
                    xk9Var.N2 = true;
                    wn9Var.b().a.n(false);
                    try {
                        xk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((hm9) xk9Var.g2).a(xk9Var, xk9Var.M2, true);
                    break;
                }
                break;
            case 1:
                xk9Var.K();
                break;
            default:
                xk9Var.P();
                break;
        }
    }
}
