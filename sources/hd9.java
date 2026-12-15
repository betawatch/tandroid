// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd9 b;

    public /* synthetic */ hd9(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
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
                kd9 kd9Var = this.b;
                md9 md9Var = kd9Var.Q;
                try {
                    kd9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                md9Var.n0 = md9Var.U.indexOf(kd9Var.e);
                md9Var.m0 = kd9Var.e;
                md9Var.invalidate();
                break;
        }
    }
}
