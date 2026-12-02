// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mf2 b;

    public /* synthetic */ kf2(mf2 mf2Var, byte b) {
        this.a = b;
        this.b = mf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mf2 mf2Var = this.b;
        switch (b) {
            case 0:
                mf2Var.c(true);
                break;
            default:
                mf2Var.e = mf2Var.b();
                byte b2 = mf2Var.f;
                byte b3 = mf2Var.h;
                bw1 bw1Var = mf2Var.a;
                if (mf2Var.b == null) {
                    lf2 lf2Var = new lf2((bw1Var.getUserConfig().e() > bw1Var.a() ? 1 : (bw1Var.getUserConfig().e() == bw1Var.a() ? 0 : -1)) == 0 ? 3 : 0, bw1Var.getCurrentAccount(), bw1Var.getResourceProvider(), mf2Var.getContext(), mf2Var.a);
                    lf2Var.n1 = 1.0f;
                    lf2Var.setWillNotDraw(false);
                    mf2Var.b = lf2Var;
                    int M = ol.M(4.0f) + (pf6.a0 ? (byte) 0 : b3);
                    int M2 = ol.M(4.0f);
                    int M3 = ol.M(4.0f);
                    if (!pf6.a0) {
                        b3 = 0;
                    }
                    lf2Var.setPadding(M, M2, M3 + b3, ol.M(b2));
                    mf2Var.b.setDelegate(new ls9(mf2Var, (byte) 21));
                    mf2Var.b.setClipChildren(false);
                    mf2Var.b.setClipToPadding(false);
                    mf2Var.addView(mf2Var.b, tye.e(-2, b2 + 70, 5));
                }
                mf2Var.c(false);
                if (!mf2Var.b.isEnabled()) {
                    mf2Var.y = false;
                    mf2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    mf2Var.y = true;
                    mf2Var.b.m(mf2Var.e, bw1Var.s8, true);
                    mf2Var.b.p(false);
                    break;
                }
        }
    }
}
