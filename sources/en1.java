// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class en1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hw1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ en1(hw1 hw1Var, int i, byte b) {
        this.a = b;
        this.b = hw1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.b9(i);
                break;
            case 1:
                hw1Var.c9(i);
                break;
            case 2:
                hw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.k(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                hw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                hw1Var.D8(i);
                break;
            case 6:
                hw1Var.C8(i);
                break;
            case 7:
                hw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                hw1Var.H9(i);
                break;
            default:
                hw1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
