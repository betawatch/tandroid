// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fd9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id9 b;

    public /* synthetic */ fd9(id9 id9Var, byte b) {
        this.a = b;
        this.b = id9Var;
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
                id9 id9Var = this.b;
                kd9 kd9Var = id9Var.Q;
                try {
                    id9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                kd9Var.n0 = kd9Var.U.indexOf(id9Var.e);
                kd9Var.m0 = id9Var.e;
                kd9Var.invalidate();
                break;
        }
    }
}
