// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class um1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ um1(zv1 zv1Var, int i, byte b) {
        this.a = b;
        this.b = zv1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.b9(i);
                break;
            case 1:
                zv1Var.c9(i);
                break;
            case 2:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.J(this.c, 0, 0, 0, false, true);
                break;
            case 4:
                zv1Var.D8(i);
                break;
            case 5:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 6:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 7:
                zv1Var.C8(i);
                break;
            case 8:
                zv1Var.H9(i);
                break;
            default:
                zv1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
