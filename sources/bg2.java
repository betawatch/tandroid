// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bg2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dg2 b;

    public /* synthetic */ bg2(dg2 dg2Var, byte b) {
        this.a = b;
        this.b = dg2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dg2 dg2Var = this.b;
        switch (b) {
            case 0:
                dg2Var.c(true);
                break;
            default:
                dg2Var.e = dg2Var.b();
                byte b2 = dg2Var.f;
                byte b3 = dg2Var.h;
                zv1 zv1Var = dg2Var.a;
                if (dg2Var.b == null) {
                    cg2 cg2Var = new cg2((zv1Var.getUserConfig().e() > zv1Var.a() ? 1 : (zv1Var.getUserConfig().e() == zv1Var.a() ? 0 : -1)) == 0 ? 3 : 0, zv1Var.getCurrentAccount(), zv1Var.getResourceProvider(), dg2Var.getContext(), dg2Var.a);
                    cg2Var.n1 = 1.0f;
                    cg2Var.setWillNotDraw(false);
                    dg2Var.b = cg2Var;
                    int M = bm.M(4.0f) + (wi6.a0 ? (byte) 0 : b3);
                    int M2 = bm.M(4.0f);
                    int M3 = bm.M(4.0f);
                    if (!wi6.a0) {
                        b3 = 0;
                    }
                    cg2Var.setPadding(M, M2, M3 + b3, bm.M(b2));
                    dg2Var.b.setDelegate(new cq6(dg2Var, (byte) 17));
                    dg2Var.b.setClipChildren(false);
                    dg2Var.b.setClipToPadding(false);
                    dg2Var.addView(dg2Var.b, o6f.e(-2, b2 + 70, 5));
                }
                dg2Var.c(false);
                if (!dg2Var.b.isEnabled()) {
                    dg2Var.y = false;
                    dg2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    dg2Var.y = true;
                    dg2Var.b.m(dg2Var.e, zv1Var.u8, true);
                    dg2Var.b.p(false);
                    break;
                }
        }
    }
}
