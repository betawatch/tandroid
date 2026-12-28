// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                yv1 yv1Var = rf2Var.a;
                if (rf2Var.b == null) {
                    qf2 qf2Var = new qf2((yv1Var.getUserConfig().e() > yv1Var.a() ? 1 : (yv1Var.getUserConfig().e() == yv1Var.a() ? 0 : -1)) == 0 ? 3 : 0, yv1Var.getCurrentAccount(), yv1Var.getResourceProvider(), rf2Var.getContext(), rf2Var.a);
                    qf2Var.q1 = 1.0f;
                    qf2Var.setWillNotDraw(false);
                    rf2Var.b = qf2Var;
                    int M = nm.M(4.0f) + (ki6.a0 ? (byte) 0 : b3);
                    int M2 = nm.M(4.0f);
                    int M3 = nm.M(4.0f);
                    if (!ki6.a0) {
                        b3 = 0;
                    }
                    qf2Var.setPadding(M, M2, M3 + b3, nm.M(b2));
                    rf2Var.b.setDelegate(new yu9(rf2Var, (byte) 23));
                    rf2Var.b.setClipChildren(false);
                    rf2Var.b.setClipToPadding(false);
                    rf2Var.addView(rf2Var.b, nqh.e(-2, b2 + 70, 5));
                }
                rf2Var.c(false);
                if (!rf2Var.b.isEnabled()) {
                    rf2Var.y = false;
                    rf2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    rf2Var.y = true;
                    rf2Var.b.m(rf2Var.e, yv1Var.y8, true);
                    rf2Var.b.p(false);
                    break;
                }
        }
    }
}
