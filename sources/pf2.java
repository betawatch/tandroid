// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class pf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rf2 b;

    public /* synthetic */ pf2(rf2 rf2Var, byte b) {
        this.a = b;
        this.b = rf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rf2 rf2Var = this.b;
        switch (b) {
            case 0:
                rf2Var.c(true);
                break;
            default:
                rf2Var.e = rf2Var.b();
                byte b2 = rf2Var.f;
                byte b3 = rf2Var.h;
                gw1 gw1Var = rf2Var.a;
                if (rf2Var.b == null) {
                    qf2 qf2Var = new qf2((gw1Var.getUserConfig().e() > gw1Var.a() ? 1 : (gw1Var.getUserConfig().e() == gw1Var.a() ? 0 : -1)) == 0 ? 3 : 0, gw1Var.getCurrentAccount(), gw1Var.getResourceProvider(), rf2Var.getContext(), rf2Var.a);
                    qf2Var.n1 = 1.0f;
                    qf2Var.setWillNotDraw(false);
                    rf2Var.b = qf2Var;
                    int M = ul.M(4.0f) + (fg6.a0 ? (byte) 0 : b3);
                    int M2 = ul.M(4.0f);
                    int M3 = ul.M(4.0f);
                    if (!fg6.a0) {
                        b3 = 0;
                    }
                    qf2Var.setPadding(M, M2, M3 + b3, ul.M(b2));
                    rf2Var.b.setDelegate(new mhd(rf2Var));
                    rf2Var.b.setClipChildren(false);
                    rf2Var.b.setClipToPadding(false);
                    rf2Var.addView(rf2Var.b, n0f.e(-2, b2 + 70, 5));
                }
                rf2Var.c(false);
                if (!rf2Var.b.isEnabled()) {
                    rf2Var.y = false;
                    rf2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    rf2Var.y = true;
                    rf2Var.b.m(rf2Var.e, gw1Var.s8, true);
                    rf2Var.b.p(false);
                    break;
                }
        }
    }
}
