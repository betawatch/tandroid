// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class o50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v37 b;
    public final /* synthetic */ g8h c;

    public /* synthetic */ o50(v37 v37Var, g8h g8hVar, byte b) {
        this.a = b;
        this.b = v37Var;
        this.c = g8hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g8h g8hVar = this.c;
        v37 v37Var = this.b;
        switch (b) {
            case 0:
                q50 q50Var = (q50) v37Var.c;
                String str = t7f.a;
                ic3 ic3Var = ((y94) q50Var).a.s;
                al U = ic3Var.U();
                ic3Var.V(U, 1032, new hc3(U, g8hVar, (byte) 11));
                break;
            default:
                q50 q50Var2 = (q50) v37Var.c;
                String str2 = t7f.a;
                ic3 ic3Var2 = ((y94) q50Var2).a.s;
                al U2 = ic3Var2.U();
                ic3Var2.V(U2, 1031, new ec3(U2, g8hVar, (byte) 24));
                break;
        }
    }
}
