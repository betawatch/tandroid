// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class kw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw9 b;

    public /* synthetic */ kw9(pw9 pw9Var, byte b) {
        this.a = b;
        this.b = pw9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                oz9 oz9Var = pw9Var.P2;
                if (oz9Var != null && pw9Var.j2 != null) {
                    pw9Var.Q2 = true;
                    oz9Var.b().a.m(false);
                    try {
                        pw9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((ay9) pw9Var.j2).a(pw9Var, pw9Var.P2, true);
                    break;
                }
                break;
            case 1:
                pw9Var.L();
                break;
            default:
                pw9Var.Q();
                break;
        }
    }
}
