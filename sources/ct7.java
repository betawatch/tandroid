// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ct7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ st7 b;
    public final /* synthetic */ ot7 c;

    public /* synthetic */ ct7(st7 st7Var, ot7 ot7Var, byte b) {
        this.a = b;
        this.b = st7Var;
        this.c = ot7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ot7 ot7Var = this.c;
        st7 st7Var = this.b;
        switch (b) {
            case 0:
                st7Var.z1(ot7Var);
                break;
            default:
                st7Var.getClass();
                ot7Var.K = null;
                jud judVar = new jud();
                judVar.max_position = ot7Var.J;
                st7Var.getConnectionsManager().sendRequest(judVar, new ws7(st7Var, (byte) 1));
                break;
        }
    }
}
