// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class m50 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v37 b;
    public final /* synthetic */ tb3 c;

    public /* synthetic */ m50(v37 v37Var, tb3 tb3Var, byte b) {
        this.a = b;
        this.b = v37Var;
        this.c = tb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                v37 v37Var = this.b;
                tb3 tb3Var = this.c;
                synchronized (tb3Var) {
                }
                q50 q50Var = (q50) v37Var.c;
                String str = t7f.a;
                ic3 ic3Var = ((y94) q50Var).a.s;
                al R = ic3Var.R((a67) ic3Var.d.e);
                ic3Var.V(R, 1013, new ec3(R, tb3Var, (byte) 19));
                break;
            default:
                v37 v37Var2 = this.b;
                tb3 tb3Var2 = this.c;
                q50 q50Var2 = (q50) v37Var2.c;
                String str2 = t7f.a;
                ic3 ic3Var2 = ((y94) q50Var2).a.s;
                al U = ic3Var2.U();
                ic3Var2.V(U, 1007, new ec3(U, tb3Var2, (byte) 14));
                break;
        }
    }
}
