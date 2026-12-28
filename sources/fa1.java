// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fa1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za1 b;

    public /* synthetic */ fa1(za1 za1Var, byte b) {
        this.a = b;
        this.b = za1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        za1 za1Var = this.b;
        switch (b) {
            case 0:
                za1Var.t0(false);
                break;
            default:
                za1Var.k0();
                break;
        }
    }
}
