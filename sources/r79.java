// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u79 b;

    public /* synthetic */ r79(u79 u79Var, byte b) {
        this.a = b;
        this.b = u79Var;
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
                u79 u79Var = this.b;
                w79 w79Var = u79Var.Q;
                try {
                    u79Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                w79Var.n0 = w79Var.U.indexOf(u79Var.e);
                w79Var.m0 = u79Var.e;
                w79Var.invalidate();
                break;
        }
    }
}
