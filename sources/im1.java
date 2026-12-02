// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class im1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ im1(ov1 ov1Var, int i, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.a9(i);
                break;
            case 1:
                ov1Var.b9(i);
                break;
            case 2:
                ov1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.K(this.c, 0, 0, 0, false, true);
                break;
            case 4:
                ov1Var.C8(i);
                break;
            case 5:
                ov1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 6:
                ov1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 7:
                ov1Var.B8(i);
                break;
            case 8:
                ov1Var.G9(i);
                break;
            default:
                ov1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
