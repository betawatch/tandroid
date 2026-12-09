// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kw1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ hn1(kw1 kw1Var, int i, byte b) {
        this.a = b;
        this.b = kw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        kw1 kw1Var = this.b;
        switch (b) {
            case 0:
                kw1Var.a9(i);
                break;
            case 1:
                kw1Var.b9(i);
                break;
            case 2:
                kw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                kw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                kw1Var.C8(i);
                break;
            case 6:
                kw1Var.B8(i);
                break;
            case 7:
                kw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                kw1Var.G9(i);
                break;
            default:
                kw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
