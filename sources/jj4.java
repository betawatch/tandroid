// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jj4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk4 b;

    public /* synthetic */ jj4(hk4 hk4Var, byte b) {
        this.a = b;
        this.b = hk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hk4 hk4Var = this.b;
        switch (b) {
            case 0:
                hk4Var.x0();
                break;
            default:
                hk4Var.w0();
                break;
        }
    }
}
