// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class qf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf2 b;

    public /* synthetic */ qf2(sf2 sf2Var, byte b) {
        this.a = b;
        this.b = sf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sf2 sf2Var = this.b;
        switch (b) {
            case 0:
                sf2Var.c(true);
                break;
            default:
                sf2Var.e = sf2Var.b();
                byte b2 = sf2Var.f;
                byte b3 = sf2Var.h;
                yv1 yv1Var = sf2Var.a;
                if (sf2Var.b == null) {
                    rf2 rf2Var = new rf2((yv1Var.getUserConfig().e() > yv1Var.a() ? 1 : (yv1Var.getUserConfig().e() == yv1Var.a() ? 0 : -1)) == 0 ? 3 : 0, yv1Var.getCurrentAccount(), yv1Var.getResourceProvider(), sf2Var.getContext(), sf2Var.a);
                    rf2Var.q1 = 1.0f;
                    rf2Var.setWillNotDraw(false);
                    sf2Var.b = rf2Var;
                    int M = nm.M(4.0f) + (fj6.a0 ? (byte) 0 : b3);
                    int M2 = nm.M(4.0f);
                    int M3 = nm.M(4.0f);
                    if (!fj6.a0) {
                        b3 = 0;
                    }
                    rf2Var.setPadding(M, M2, M3 + b3, nm.M(b2));
                    sf2Var.b.setDelegate(new sw9(sf2Var, (byte) 23));
                    sf2Var.b.setClipChildren(false);
                    sf2Var.b.setClipToPadding(false);
                    sf2Var.addView(sf2Var.b, euh.e(-2, b2 + 70, 5));
                }
                sf2Var.c(false);
                if (!sf2Var.b.isEnabled()) {
                    sf2Var.y = false;
                    sf2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    sf2Var.y = true;
                    sf2Var.b.m(sf2Var.e, yv1Var.y8, true);
                    sf2Var.b.p(false);
                    break;
                }
        }
    }
}
