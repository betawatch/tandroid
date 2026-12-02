// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class u89 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y89 b;

    public /* synthetic */ u89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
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
                y89 y89Var = this.b;
                a99 a99Var = y89Var.Q;
                try {
                    y89Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                a99Var.n0 = a99Var.U.indexOf(y89Var.e);
                a99Var.m0 = y89Var.e;
                a99Var.invalidate();
                break;
        }
    }
}
