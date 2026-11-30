// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class de2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ge2 b;

    public /* synthetic */ de2(ge2 ge2Var, byte b) {
        this.a = b;
        this.b = ge2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ge2 ge2Var = this.b;
        switch (b) {
            case 0:
                ge2Var.c(true);
                break;
            default:
                ge2Var.e = ge2Var.b();
                byte b2 = ge2Var.f;
                byte b3 = ge2Var.h;
                cv1 cv1Var = ge2Var.a;
                if (ge2Var.b == null) {
                    ee2 ee2Var = new ee2((cv1Var.getUserConfig().e() > cv1Var.a() ? 1 : (cv1Var.getUserConfig().e() == cv1Var.a() ? 0 : -1)) == 0 ? 3 : 0, cv1Var.getCurrentAccount(), cv1Var.getResourceProvider(), ge2Var.getContext(), ge2Var.a);
                    ee2Var.n1 = 1.0f;
                    ee2Var.setWillNotDraw(false);
                    ge2Var.b = ee2Var;
                    int M = hl.M(4.0f) + (xd6.a0 ? (byte) 0 : b3);
                    int M2 = hl.M(4.0f);
                    int M3 = hl.M(4.0f);
                    if (!xd6.a0) {
                        b3 = 0;
                    }
                    ee2Var.setPadding(M, M2, M3 + b3, hl.M(b2));
                    ge2Var.b.setDelegate(new al6(ge2Var, (byte) 18));
                    ge2Var.b.setClipChildren(false);
                    ge2Var.b.setClipToPadding(false);
                    ge2Var.addView(ge2Var.b, rwe.e(-2, b2 + 70, 5));
                }
                ge2Var.c(false);
                if (!ge2Var.b.isEnabled()) {
                    ge2Var.y = false;
                    ge2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    ge2Var.y = true;
                    ge2Var.b.m(ge2Var.e, cv1Var.s8, true);
                    ge2Var.b.p(false);
                    break;
                }
        }
    }
}
