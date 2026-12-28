// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yv1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ fn1(yv1 yv1Var, int i, byte b) {
        this.a = b;
        this.b = yv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.l9(i);
                break;
            case 1:
                yv1Var.m9(i);
                break;
            case 2:
                yv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                yv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                yv1Var.N8(i);
                break;
            case 6:
                yv1Var.M8(i);
                break;
            case 7:
                yv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                yv1Var.R9(i);
                break;
            default:
                yv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
