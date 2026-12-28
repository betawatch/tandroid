// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kn3 b;

    public /* synthetic */ dn3(kn3 kn3Var, byte b) {
        this.a = b;
        this.b = kn3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kn3 kn3Var = this.b;
        switch (b) {
            case 0:
                for (ym3 ym3Var : kn3Var.V.i0) {
                    ((tb6) ym3Var.a.getLayoutManager()).u = false;
                }
                break;
            default:
                kn3Var.K();
                break;
        }
    }
}
