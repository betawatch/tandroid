// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qc9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc9 b;

    public /* synthetic */ qc9(tc9 tc9Var, byte b) {
        this.a = b;
        this.b = tc9Var;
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
                tc9 tc9Var = this.b;
                vc9 vc9Var = tc9Var.T;
                try {
                    tc9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                vc9Var.q0 = vc9Var.a0.indexOf(tc9Var.e);
                vc9Var.p0 = tc9Var.e;
                vc9Var.invalidate();
                break;
        }
    }
}
