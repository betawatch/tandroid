// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o99 b;

    public /* synthetic */ l99(o99 o99Var, byte b) {
        this.a = b;
        this.b = o99Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().u()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                break;
            default:
                o99 o99Var = this.b;
                q99 q99Var = o99Var.Q;
                try {
                    o99Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                q99Var.n0 = q99Var.U.indexOf(o99Var.e);
                q99Var.m0 = o99Var.e;
                q99Var.invalidate();
                break;
        }
    }
}
