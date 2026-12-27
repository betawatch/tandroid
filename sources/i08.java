// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i08 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y08 b;
    public final /* synthetic */ u08 c;

    public /* synthetic */ i08(y08 y08Var, u08 u08Var, byte b) {
        this.a = b;
        this.b = y08Var;
        this.c = u08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u08 u08Var = this.c;
        y08 y08Var = this.b;
        switch (b) {
            case 0:
                y08Var.z1(u08Var);
                break;
            default:
                y08Var.getClass();
                u08Var.K = null;
                g2d g2dVar = new g2d();
                g2dVar.max_position = u08Var.J;
                y08Var.getConnectionsManager().sendRequest(g2dVar, new c08(y08Var, (byte) 1));
                break;
        }
    }
}
