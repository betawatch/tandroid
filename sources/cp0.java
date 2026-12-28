// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rp0 b;

    public /* synthetic */ cp0(rp0 rp0Var, byte b) {
        this.a = b;
        this.b = rp0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rp0 rp0Var = this.b;
        switch (b) {
            case 0:
                rp0Var.a(null);
                break;
            default:
                nm.h3(new cp0(rp0Var, (byte) 0));
                break;
        }
    }
}
