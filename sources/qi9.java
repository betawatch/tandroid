// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qi9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi9 b;

    public /* synthetic */ qi9(vi9 vi9Var, byte b) {
        this.a = b;
        this.b = vi9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vi9 vi9Var = this.b;
        switch (b) {
            case 0:
                vl9 vl9Var = vi9Var.M2;
                if (vl9Var != null && vi9Var.g2 != null) {
                    vi9Var.N2 = true;
                    vl9Var.b().a.n(false);
                    try {
                        vi9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((gk9) vi9Var.g2).a(vi9Var, vi9Var.M2, true);
                    break;
                }
                break;
            case 1:
                vi9Var.K();
                break;
            default:
                vi9Var.P();
                break;
        }
    }
}
