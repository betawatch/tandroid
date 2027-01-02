// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class gm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ku1 b;
    public final /* synthetic */ int c;

    public /* synthetic */ gm1(ku1 ku1Var, int i, byte b) {
        this.a = b;
        this.b = ku1Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ku1 ku1Var = this.b;
        switch (b) {
            case 0:
                ku1Var.l9(i);
                break;
            case 1:
                ku1Var.m9(i);
                break;
            case 2:
                ku1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 3:
                this.b.m(this.c, 0, false, 0, true, 0);
                break;
            case 4:
                ku1Var.N8(i);
                break;
            case 5:
                ku1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 6:
                ku1Var.M8(i);
                break;
            case 7:
                ku1Var.getConnectionsManager().cancelRequest(i, true);
                break;
            case 8:
                ku1Var.R9(i);
                break;
            default:
                ku1Var.getConnectionsManager().cancelRequest(i, true);
                break;
        }
    }
}
