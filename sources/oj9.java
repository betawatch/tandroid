// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oj9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tj9 b;

    public /* synthetic */ oj9(tj9 tj9Var, byte b) {
        this.a = b;
        this.b = tj9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tj9 tj9Var = this.b;
        switch (b) {
            case 0:
                sm9 sm9Var = tj9Var.M2;
                if (sm9Var != null && tj9Var.g2 != null) {
                    tj9Var.N2 = true;
                    sm9Var.b().a.m(false);
                    try {
                        tj9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((dl9) tj9Var.g2).a(tj9Var, tj9Var.M2, true);
                    break;
                }
                break;
            case 1:
                tj9Var.K();
                break;
            default:
                tj9Var.P();
                break;
        }
    }
}
