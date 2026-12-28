// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class rf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ rf4(zf4 zf4Var, int i, byte b) {
        this.a = b;
        this.b = zf4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                mg4 mg4Var = zf4Var.f0;
                if (mg4Var != null) {
                    mg4Var.b(zf4Var, i);
                }
                zf4Var.i();
                break;
            case 1:
                zf4Var.C0.add(Integer.valueOf(i));
                break;
            case 2:
                zf4Var.C0.remove(Integer.valueOf(i));
                break;
            default:
                zf4Var.C0.remove(Integer.valueOf(i));
                break;
        }
    }
}
