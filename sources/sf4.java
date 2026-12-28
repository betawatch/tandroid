// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class sf4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zf4 b;
    public final /* synthetic */ yf4 c;

    public /* synthetic */ sf4(zf4 zf4Var, yf4 yf4Var, byte b) {
        this.a = b;
        this.b = zf4Var;
        this.c = yf4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yf4 yf4Var = this.c;
        zf4 zf4Var = this.b;
        switch (b) {
            case 0:
                zf4Var.n(yf4Var, null);
                yf4Var.f.freeResources();
                break;
            default:
                yf4Var.m = null;
                zf4Var.E0.remove(yf4Var);
                yf4Var.l = true;
                break;
        }
    }
}
