// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class cn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gw1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ cn1(gw1 gw1Var, int i, byte b) {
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
                gw1Var.a9(i);
                break;
            case 1:
                gw1Var.b9(i);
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
                gw1Var.C8(i);
                break;
            case 6:
                gw1Var.B8(i);
                break;
            case 7:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                gw1Var.G9(i);
                break;
            default:
                gw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
