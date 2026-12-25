// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class uo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ uo1(wx1 wx1Var, int i, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.i9(i);
                break;
            case 1:
                wx1Var.j9(i);
                break;
            case 2:
                wx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                wx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                wx1Var.K8(i);
                break;
            case 6:
                wx1Var.J8(i);
                break;
            case 7:
                wx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                wx1Var.O9(i);
                break;
            default:
                wx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
