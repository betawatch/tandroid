// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nf2 b;

    public /* synthetic */ lf2(nf2 nf2Var, byte b) {
        this.a = b;
        this.b = nf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nf2 nf2Var = this.b;
        switch (b) {
            case 0:
                nf2Var.c(true);
                break;
            default:
                nf2Var.e = nf2Var.b();
                byte b2 = nf2Var.f;
                byte b3 = nf2Var.h;
                cw1 cw1Var = nf2Var.a;
                if (nf2Var.b == null) {
                    mf2 mf2Var = new mf2((cw1Var.getUserConfig().e() > cw1Var.a() ? 1 : (cw1Var.getUserConfig().e() == cw1Var.a() ? 0 : -1)) == 0 ? 3 : 0, cw1Var.getCurrentAccount(), cw1Var.getResourceProvider(), nf2Var.getContext(), nf2Var.a);
                    mf2Var.n1 = 1.0f;
                    mf2Var.setWillNotDraw(false);
                    nf2Var.b = mf2Var;
                    int M = pl.M(4.0f) + (qf6.a0 ? (byte) 0 : b3);
                    int M2 = pl.M(4.0f);
                    int M3 = pl.M(4.0f);
                    if (!qf6.a0) {
                        b3 = 0;
                    }
                    mf2Var.setPadding(M, M2, M3 + b3, pl.M(b2));
                    nf2Var.b.setDelegate(new ls9(nf2Var, (byte) 21));
                    nf2Var.b.setClipChildren(false);
                    nf2Var.b.setClipToPadding(false);
                    nf2Var.addView(nf2Var.b, sye.e(-2, b2 + 70, 5));
                }
                nf2Var.c(false);
                if (!nf2Var.b.isEnabled()) {
                    nf2Var.y = false;
                    nf2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    nf2Var.y = true;
                    nf2Var.b.m(nf2Var.e, cw1Var.s8, true);
                    nf2Var.b.p(false);
                    break;
                }
        }
    }
}
