// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ck9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fk9 b;

    public /* synthetic */ ck9(fk9 fk9Var, byte b) {
        this.a = b;
        this.b = fk9Var;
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
                fk9 fk9Var = this.b;
                hk9 hk9Var = fk9Var.T;
                try {
                    fk9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                hk9Var.q0 = hk9Var.a0.indexOf(fk9Var.e);
                hk9Var.p0 = fk9Var.e;
                hk9Var.invalidate();
                break;
        }
    }
}
