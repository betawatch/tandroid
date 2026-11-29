// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class af2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cf2 b;

    public /* synthetic */ af2(cf2 cf2Var, byte b) {
        this.a = b;
        this.b = cf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cf2 cf2Var = this.b;
        switch (b) {
            case 0:
                cf2Var.c(true);
                break;
            default:
                cf2Var.e = cf2Var.b();
                byte b2 = cf2Var.f;
                byte b3 = cf2Var.h;
                zv1 zv1Var = cf2Var.a;
                if (cf2Var.b == null) {
                    bf2 bf2Var = new bf2((zv1Var.getUserConfig().e() > zv1Var.a() ? 1 : (zv1Var.getUserConfig().e() == zv1Var.a() ? 0 : -1)) == 0 ? 3 : 0, zv1Var.getCurrentAccount(), zv1Var.getResourceProvider(), cf2Var.getContext(), cf2Var.a);
                    bf2Var.n1 = 1.0f;
                    bf2Var.setWillNotDraw(false);
                    cf2Var.b = bf2Var;
                    int L = hm.L(4.0f) + (nd6.a0 ? (byte) 0 : b3);
                    int L2 = hm.L(4.0f);
                    int L3 = hm.L(4.0f);
                    if (!nd6.a0) {
                        b3 = 0;
                    }
                    bf2Var.setPadding(L, L2, L3 + b3, hm.L(b2));
                    cf2Var.b.setDelegate(new rk6(cf2Var, (byte) 18));
                    cf2Var.b.setClipChildren(false);
                    cf2Var.b.setClipToPadding(false);
                    cf2Var.addView(cf2Var.b, dve.e(-2, b2 + 70, 5));
                }
                cf2Var.c(false);
                if (!cf2Var.b.isEnabled()) {
                    cf2Var.y = false;
                    cf2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    cf2Var.y = true;
                    cf2Var.b.m(cf2Var.e, zv1Var.r8, true);
                    cf2Var.b.p(false);
                    break;
                }
        }
    }
}
