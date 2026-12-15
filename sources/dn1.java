// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ dn1(gw1 gw1Var, int i, byte b) {
        this.a = b;
        this.b = gw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.X8(i);
                break;
            case 1:
                gw1Var.Y8(i);
                break;
            case 2:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                gw1Var.z8(i);
                break;
            case 6:
                gw1Var.y8(i);
                break;
            case 7:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                gw1Var.D9(i);
                break;
            default:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
