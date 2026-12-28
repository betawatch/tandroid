// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd4 b;

    public /* synthetic */ kd4(xd4 xd4Var, byte b) {
        this.a = b;
        this.b = xd4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xd4 xd4Var = this.b;
        switch (b) {
            case 0:
                xd4Var.C();
                break;
            default:
                xd4Var.requestLayout();
                break;
        }
    }
}
