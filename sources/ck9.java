// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ck9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk9 b;

    public /* synthetic */ ck9(gk9 gk9Var, byte b) {
        this.a = b;
        this.b = gk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gk9 gk9Var = this.b;
        switch (b) {
            case 0:
                cn9 cn9Var = gk9Var.P2;
                if (cn9Var != null && gk9Var.j2 != null) {
                    gk9Var.Q2 = true;
                    cn9Var.b().a.m(false);
                    try {
                        gk9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((pl9) gk9Var.j2).a(gk9Var, gk9Var.P2, true);
                    break;
                }
                break;
            case 1:
                gk9Var.L();
                break;
            default:
                gk9Var.Q();
                break;
        }
    }
}
