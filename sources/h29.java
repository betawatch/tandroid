// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q29 b;

    public /* synthetic */ h29(q29 q29Var, byte b) {
        this.a = b;
        this.b = q29Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        q29 q29Var = this.b;
        switch (b) {
            case 0:
                q29Var.c();
                break;
            case 1:
                q29Var.d();
                break;
            case 2:
                q29Var.g(false);
                break;
            default:
                q29Var.e();
                break;
        }
    }
}
