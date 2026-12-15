// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ed9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd9 b;

    public /* synthetic */ ed9(hd9 hd9Var, byte b) {
        this.a = b;
        this.b = hd9Var;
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
                hd9 hd9Var = this.b;
                jd9 jd9Var = hd9Var.Q;
                try {
                    hd9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                jd9Var.n0 = jd9Var.U.indexOf(hd9Var.e);
                jd9Var.m0 = hd9Var.e;
                jd9Var.invalidate();
                break;
        }
    }
}
