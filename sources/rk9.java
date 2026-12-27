// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rk9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uk9 b;

    public /* synthetic */ rk9(uk9 uk9Var, byte b) {
        this.a = b;
        this.b = uk9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().x() != null && !this.b.a.getImageReceiver().x().m0 && !this.b.a.getImageReceiver().x().u()) {
                    this.b.a.getImageReceiver().x().start();
                }
                this.b.I = false;
                break;
            default:
                uk9 uk9Var = this.b;
                wk9 wk9Var = uk9Var.T;
                try {
                    uk9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                wk9Var.q0 = wk9Var.a0.indexOf(uk9Var.e);
                wk9Var.p0 = uk9Var.e;
                wk9Var.invalidate();
                break;
        }
    }
}
