// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class s69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v69 b;

    public /* synthetic */ s69(v69 v69Var, byte b) {
        this.a = b;
        this.b = v69Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().t()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                break;
            default:
                v69 v69Var = this.b;
                x69 x69Var = v69Var.Q;
                try {
                    v69Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                x69Var.n0 = x69Var.U.indexOf(v69Var.e);
                x69Var.m0 = v69Var.e;
                x69Var.invalidate();
                break;
        }
    }
}
