// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ql9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tl9 b;

    public /* synthetic */ ql9(tl9 tl9Var, byte b) {
        this.a = b;
        this.b = tl9Var;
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
                tl9 tl9Var = this.b;
                vl9 vl9Var = tl9Var.T;
                try {
                    tl9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                vl9Var.q0 = vl9Var.a0.indexOf(tl9Var.e);
                vl9Var.p0 = tl9Var.e;
                vl9Var.invalidate();
                break;
        }
    }
}
