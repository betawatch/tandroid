// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ic9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lc9 b;

    public /* synthetic */ ic9(lc9 lc9Var, byte b) {
        this.a = b;
        this.b = lc9Var;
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
                lc9 lc9Var = this.b;
                nc9 nc9Var = lc9Var.Q;
                try {
                    lc9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                nc9Var.n0 = nc9Var.U.indexOf(lc9Var.e);
                nc9Var.m0 = lc9Var.e;
                nc9Var.invalidate();
                break;
        }
    }
}
