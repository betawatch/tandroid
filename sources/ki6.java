// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ki6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ li6 b;

    public /* synthetic */ ki6(li6 li6Var, byte b) {
        this.a = b;
        this.b = li6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        li6 li6Var = this.b;
        switch (b) {
            case 0:
                mi6 mi6Var = li6Var.d;
                if (li6Var.b) {
                    boolean z = mi6Var.M;
                    p59 p59Var = mi6Var.L;
                    fi1 fi1Var = mi6Var.n;
                    if (z && System.currentTimeMillis() - li6Var.a >= 10000) {
                        fi1Var.setAnimation(p59Var);
                        p59Var.I(0, false, false);
                        p59Var.u0 = new ki6(li6Var, (byte) 1);
                        fi1Var.d();
                        li6Var.a = System.currentTimeMillis();
                    }
                    fi1Var.postDelayed(li6Var.c, 1000L);
                    break;
                }
                break;
            case 1:
                hl.d3(new ki6(li6Var, (byte) 2));
                break;
            default:
                mi6 mi6Var2 = li6Var.d;
                p59 p59Var2 = mi6Var2.K;
                p59Var2.I(0, false, false);
                mi6Var2.n.setAnimation(p59Var2);
                break;
        }
    }
}
