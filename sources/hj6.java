// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ij6 b;

    public /* synthetic */ hj6(ij6 ij6Var, byte b) {
        this.a = b;
        this.b = ij6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ij6 ij6Var = this.b;
        switch (b) {
            case 0:
                jj6 jj6Var = ij6Var.d;
                if (ij6Var.b) {
                    boolean z = jj6Var.M;
                    t69 t69Var = jj6Var.L;
                    ri1 ri1Var = jj6Var.n;
                    if (z && System.currentTimeMillis() - ij6Var.a >= 10000) {
                        ri1Var.setAnimation(t69Var);
                        t69Var.I(0, false, false);
                        t69Var.u0 = new hj6(ij6Var, (byte) 1);
                        ri1Var.d();
                        ij6Var.a = System.currentTimeMillis();
                    }
                    ri1Var.postDelayed(ij6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                gl.d3(new hj6(ij6Var, (byte) 2));
                break;
            default:
                jj6 jj6Var2 = ij6Var.d;
                t69 t69Var2 = jj6Var2.K;
                t69Var2.I(0, false, false);
                jj6Var2.n.setAnimation(t69Var2);
                break;
        }
    }
}
