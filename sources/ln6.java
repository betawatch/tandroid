// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mn6 b;

    public /* synthetic */ ln6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                nn6 nn6Var = mn6Var.d;
                if (mn6Var.b) {
                    boolean z = nn6Var.N;
                    cd9 cd9Var = nn6Var.M;
                    lj1 lj1Var = nn6Var.n;
                    if (z && System.currentTimeMillis() - mn6Var.a >= 10000) {
                        lj1Var.setAnimation(cd9Var);
                        cd9Var.J(0, false, false);
                        cd9Var.s0 = new ln6(mn6Var, (byte) 1);
                        lj1Var.d();
                        mn6Var.a = System.currentTimeMillis();
                    }
                    lj1Var.postDelayed(mn6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                bm.g3(new ln6(mn6Var, (byte) 2));
                break;
            default:
                nn6 nn6Var2 = mn6Var.d;
                cd9 cd9Var2 = nn6Var2.L;
                cd9Var2.J(0, false, false);
                nn6Var2.n.setAnimation(cd9Var2);
                break;
        }
    }
}
