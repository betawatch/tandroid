// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ah7(ov2 ov2Var, int i, byte b) {
        this.a = b;
        this.b = ov2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ov2 ov2Var = this.b;
        switch (b) {
            case 0:
                ov2Var.accept(Integer.valueOf(i));
                break;
            default:
                ov2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
