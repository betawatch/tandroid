// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class io4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ po4 b;

    public /* synthetic */ io4(po4 po4Var, byte b) {
        this.a = b;
        this.b = po4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        po4 po4Var = this.b;
        switch (b) {
            case 0:
                po4Var.t();
                if (po4Var.b.g()) {
                    ol.e3(this, 500L);
                    break;
                }
                break;
            default:
                if (!po4Var.b.D()) {
                    po4Var.x = false;
                    po4Var.q(false);
                    po4Var.z = false;
                    break;
                } else {
                    ol.e3(this, 1500L);
                    break;
                }
        }
    }
}
