// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class m99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p99 b;

    public /* synthetic */ m99(p99 p99Var, byte b) {
        this.a = b;
        this.b = p99Var;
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
                p99 p99Var = this.b;
                r99 r99Var = p99Var.Q;
                try {
                    p99Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                r99Var.n0 = r99Var.U.indexOf(p99Var.e);
                r99Var.m0 = p99Var.e;
                r99Var.invalidate();
                break;
        }
    }
}
