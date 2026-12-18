// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class gt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt4 b;

    public /* synthetic */ gt4(nt4 nt4Var, byte b) {
        this.a = b;
        this.b = nt4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt4 nt4Var = this.b;
        switch (b) {
            case 0:
                nt4Var.t();
                if (nt4Var.b.g()) {
                    cm.g3(this, 500L);
                    break;
                }
                break;
            default:
                if (!nt4Var.b.A()) {
                    nt4Var.y = false;
                    nt4Var.q(false);
                    nt4Var.A = false;
                    break;
                } else {
                    cm.g3(this, 1500L);
                    break;
                }
        }
    }
}
