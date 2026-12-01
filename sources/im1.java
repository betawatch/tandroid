// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
