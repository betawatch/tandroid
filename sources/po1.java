// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qx1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ po1(qx1 qx1Var, int i, byte b) {
        this.a = b;
        this.b = qx1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        qx1 qx1Var = this.b;
        switch (b) {
            case 0:
                qx1Var.l9(i);
                break;
            case 1:
                qx1Var.m9(i);
                break;
            case 2:
                qx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                qx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                qx1Var.N8(i);
                break;
            case 6:
                qx1Var.M8(i);
                break;
            case 7:
                qx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                qx1Var.R9(i);
                break;
            default:
                qx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
