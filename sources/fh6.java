// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh6 b;

    public /* synthetic */ fh6(gh6 gh6Var, byte b) {
        this.a = b;
        this.b = gh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gh6 gh6Var = this.b;
        switch (b) {
            case 0:
                hh6 hh6Var = gh6Var.d;
                if (gh6Var.b) {
                    boolean z = hh6Var.M;
                    j49 j49Var = hh6Var.L;
                    fi1 fi1Var = hh6Var.n;
                    if (z && System.currentTimeMillis() - gh6Var.a >= 10000) {
                        fi1Var.setAnimation(j49Var);
                        j49Var.I(0, false, false);
                        j49Var.u0 = new fh6(gh6Var, (byte) 1);
                        fi1Var.d();
                        gh6Var.a = System.currentTimeMillis();
                    }
                    fi1Var.postDelayed(gh6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                gl.d3(new fh6(gh6Var, (byte) 2));
                break;
            default:
                hh6 hh6Var2 = gh6Var.d;
                j49 j49Var2 = hh6Var2.K;
                j49Var2.I(0, false, false);
                hh6Var2.n.setAnimation(j49Var2);
                break;
        }
    }
}
