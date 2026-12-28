// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q51 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x51 b;

    public /* synthetic */ q51(x51 x51Var, byte b) {
        this.a = b;
        this.b = x51Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        x51 x51Var = this.b;
        switch (b) {
            case 0:
                x51Var.r0();
                break;
            case 1:
                x51Var.v0();
                break;
            default:
                q51 q51Var = x51Var.e;
                nm.r(q51Var);
                nm.i3(q51Var, 5000L);
                break;
        }
    }
}
