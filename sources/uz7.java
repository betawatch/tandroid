// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k08 b;
    public final /* synthetic */ g08 c;

    public /* synthetic */ uz7(k08 k08Var, g08 g08Var, byte b) {
        this.a = b;
        this.b = k08Var;
        this.c = g08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g08 g08Var = this.c;
        k08 k08Var = this.b;
        switch (b) {
            case 0:
                k08Var.z1(g08Var);
                break;
            default:
                k08Var.getClass();
                g08Var.K = null;
                y0d y0dVar = new y0d();
                y0dVar.max_position = g08Var.J;
                k08Var.getConnectionsManager().sendRequest(y0dVar, new oz7(k08Var, (byte) 1));
                break;
        }
    }
}
