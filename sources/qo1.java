// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rx1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ qo1(rx1 rx1Var, int i, byte b) {
        this.a = b;
        this.b = rx1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.l9(i);
                break;
            case 1:
                rx1Var.m9(i);
                break;
            case 2:
                rx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.l(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                rx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 5:
                rx1Var.N8(i);
                break;
            case 6:
                rx1Var.M8(i);
                break;
            case 7:
                rx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                rx1Var.R9(i);
                break;
            default:
                rx1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
