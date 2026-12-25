// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mt6 b;

    public /* synthetic */ lt6(mt6 mt6Var, byte b) {
        this.a = b;
        this.b = mt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mt6 mt6Var = this.b;
        switch (b) {
            case 0:
                nt6 nt6Var = mt6Var.d;
                if (mt6Var.b) {
                    boolean z = nt6Var.Q;
                    vi9 vi9Var = nt6Var.P;
                    fl1 fl1Var = nt6Var.n;
                    if (z && System.currentTimeMillis() - mt6Var.a >= 10000) {
                        fl1Var.setAnimation(vi9Var);
                        vi9Var.J(0, false, false);
                        vi9Var.v0 = new lt6(mt6Var, (byte) 1);
                        fl1Var.d();
                        mt6Var.a = System.currentTimeMillis();
                    }
                    fl1Var.postDelayed(mt6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                cn.g3(new lt6(mt6Var, (byte) 2));
                break;
            default:
                nt6 nt6Var2 = mt6Var.d;
                vi9 vi9Var2 = nt6Var2.O;
                vi9Var2.J(0, false, false);
                nt6Var2.n.setAnimation(vi9Var2);
                break;
        }
    }
}
