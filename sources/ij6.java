// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj6 b;

    public /* synthetic */ ij6(jj6 jj6Var, byte b) {
        this.a = b;
        this.b = jj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                kj6 kj6Var = jj6Var.d;
                if (jj6Var.b) {
                    boolean z = kj6Var.M;
                    r69 r69Var = kj6Var.L;
                    ri1 ri1Var = kj6Var.n;
                    if (z && System.currentTimeMillis() - jj6Var.a >= 10000) {
                        ri1Var.setAnimation(r69Var);
                        r69Var.I(0, false, false);
                        r69Var.u0 = new ij6(jj6Var, (byte) 1);
                        ri1Var.d();
                        jj6Var.a = System.currentTimeMillis();
                    }
                    ri1Var.postDelayed(jj6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                gl.d3(new ij6(jj6Var, (byte) 2));
                break;
            default:
                kj6 kj6Var2 = jj6Var.d;
                r69 r69Var2 = kj6Var2.K;
                r69Var2.I(0, false, false);
                kj6Var2.n.setAnimation(r69Var2);
                break;
        }
    }
}
