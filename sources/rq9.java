// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rq9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wq9 b;

    public /* synthetic */ rq9(wq9 wq9Var, byte b) {
        this.a = b;
        this.b = wq9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wq9 wq9Var = this.b;
        switch (b) {
            case 0:
                vt9 vt9Var = wq9Var.M2;
                if (vt9Var != null && wq9Var.g2 != null) {
                    wq9Var.N2 = true;
                    vt9Var.b().a.m(false);
                    try {
                        wq9Var.performHapticFeedback(0);
                    } catch (Exception unused) {
                    }
                    ((is9) wq9Var.g2).a(wq9Var, wq9Var.M2, true);
                    break;
                }
                break;
            case 1:
                wq9Var.L();
                break;
            default:
                wq9Var.Q();
                break;
        }
    }
}
