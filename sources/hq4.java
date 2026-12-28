// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class hq4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq4 b;

    public /* synthetic */ hq4(oq4 oq4Var, byte b) {
        this.a = b;
        this.b = oq4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        oq4 oq4Var = this.b;
        switch (b) {
            case 0:
                oq4Var.t();
                if (oq4Var.b.g()) {
                    nm.i3(this, 500L);
                    break;
                }
                break;
            default:
                if (!oq4Var.b.z()) {
                    oq4Var.y = false;
                    oq4Var.q(false);
                    oq4Var.A = false;
                    break;
                } else {
                    nm.i3(this, 1500L);
                    break;
                }
        }
    }
}
