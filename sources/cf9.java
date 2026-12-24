// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class cf9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff9 b;

    public /* synthetic */ cf9(ff9 ff9Var, byte b) {
        this.a = b;
        this.b = ff9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().x() != null && !this.b.a.getImageReceiver().x().j0 && !this.b.a.getImageReceiver().x().u()) {
                    this.b.a.getImageReceiver().x().start();
                }
                this.b.F = false;
                break;
            default:
                ff9 ff9Var = this.b;
                hf9 hf9Var = ff9Var.Q;
                try {
                    ff9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                hf9Var.n0 = hf9Var.U.indexOf(ff9Var.e);
                hf9Var.m0 = ff9Var.e;
                hf9Var.invalidate();
                break;
        }
    }
}
