// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ot6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt6 b;

    public /* synthetic */ ot6(pt6 pt6Var, byte b) {
        this.a = b;
        this.b = pt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pt6 pt6Var = this.b;
        switch (b) {
            case 0:
                qt6 qt6Var = pt6Var.d;
                if (pt6Var.b) {
                    boolean z = qt6Var.Q;
                    vj9 vj9Var = qt6Var.P;
                    hl1 hl1Var = qt6Var.n;
                    if (z && System.currentTimeMillis() - pt6Var.a >= 10000) {
                        hl1Var.setAnimation(vj9Var);
                        vj9Var.J(0, false, false);
                        vj9Var.v0 = new ot6(pt6Var, (byte) 1);
                        hl1Var.d();
                        pt6Var.a = System.currentTimeMillis();
                    }
                    hl1Var.postDelayed(pt6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                cn.g3(new ot6(pt6Var, (byte) 2));
                break;
            default:
                qt6 qt6Var2 = pt6Var.d;
                vj9 vj9Var2 = qt6Var2.O;
                vj9Var2.J(0, false, false);
                qt6Var2.n.setAnimation(vj9Var2);
                break;
        }
    }
}
