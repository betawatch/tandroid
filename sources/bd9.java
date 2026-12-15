// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed9 b;

    public /* synthetic */ bd9(ed9 ed9Var, byte b) {
        this.a = b;
        this.b = ed9Var;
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
                ed9 ed9Var = this.b;
                gd9 gd9Var = ed9Var.Q;
                try {
                    ed9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                gd9Var.n0 = gd9Var.U.indexOf(ed9Var.e);
                gd9Var.m0 = ed9Var.e;
                gd9Var.invalidate();
                break;
        }
    }
}
