// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ft6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gt6 b;

    public /* synthetic */ ft6(gt6 gt6Var, byte b) {
        this.a = b;
        this.b = gt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gt6 gt6Var = this.b;
        switch (b) {
            case 0:
                ht6 ht6Var = gt6Var.d;
                if (gt6Var.b) {
                    boolean z = ht6Var.Q;
                    qi9 qi9Var = ht6Var.P;
                    al1 al1Var = ht6Var.n;
                    if (z && System.currentTimeMillis() - gt6Var.a >= 10000) {
                        al1Var.setAnimation(qi9Var);
                        qi9Var.J(0, false, false);
                        qi9Var.v0 = new ft6(gt6Var, (byte) 1);
                        al1Var.d();
                        gt6Var.a = System.currentTimeMillis();
                    }
                    al1Var.postDelayed(gt6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                an.h3(new ft6(gt6Var, (byte) 2));
                break;
            default:
                ht6 ht6Var2 = gt6Var.d;
                qi9 qi9Var2 = ht6Var2.O;
                qi9Var2.J(0, false, false);
                ht6Var2.n.setAnimation(qi9Var2);
                break;
        }
    }
}
