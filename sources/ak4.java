// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ak4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bk4 b;

    public /* synthetic */ ak4(bk4 bk4Var, byte b) {
        this.a = b;
        this.b = bk4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bk4 bk4Var = this.b;
        switch (b) {
            case 0:
                bk4Var.d();
                break;
            case 1:
                bk4Var.a();
                break;
            default:
                bk4Var.b(bk4Var.H);
                break;
        }
    }
}
