// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class st8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xt8 b;

    public /* synthetic */ st8(xt8 xt8Var, byte b) {
        this.a = b;
        this.b = xt8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xt8 xt8Var = this.b;
        switch (b) {
            case 0:
                e21.u(xt8Var.getContext(), "https://" + gj7.w1(xt8Var.S1).S2 + "/nft/" + xt8Var.x2.slug);
                break;
            case 1:
                try {
                    xt8Var.c.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                xt8Var.i2.c(xt8Var.E2);
                break;
            default:
                xt8Var.I2[0].setVisibility(8);
                break;
        }
    }
}
