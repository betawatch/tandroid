// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pv2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw2 b;

    public /* synthetic */ pv2(bw2 bw2Var, byte b) {
        this.a = b;
        this.b = bw2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bw2 bw2Var = this.b;
        switch (b) {
            case 0:
                bw2Var.m0();
                break;
            case 1:
                if (bw2Var.N) {
                    bw2Var.d.d.requestFocus();
                    nm.J3(bw2Var.d.d);
                    break;
                }
                break;
            default:
                bw2Var.presentFragment(yv1.ra(bw2Var.L), true);
                break;
        }
    }
}
