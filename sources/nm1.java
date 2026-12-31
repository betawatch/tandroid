// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class nm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ nm1(wu1 wu1Var, int i, byte b) {
        this.a = b;
        this.b = wu1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.l9(i);
                break;
            case 1:
                wu1Var.m9(i);
                break;
            case 2:
                wu1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                wu1Var.N8(i);
                break;
            case 5:
                wu1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 6:
                wu1Var.M8(i);
                break;
            case 7:
                wu1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                wu1Var.R9(i);
                break;
            default:
                wu1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
