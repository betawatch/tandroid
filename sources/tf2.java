// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vf2 b;

    public /* synthetic */ tf2(vf2 vf2Var, byte b) {
        this.a = b;
        this.b = vf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vf2 vf2Var = this.b;
        switch (b) {
            case 0:
                vf2Var.c(true);
                break;
            default:
                vf2Var.e = vf2Var.b();
                byte b2 = vf2Var.f;
                byte b3 = vf2Var.h;
                kw1 kw1Var = vf2Var.a;
                if (vf2Var.b == null) {
                    uf2 uf2Var = new uf2((kw1Var.getUserConfig().e() > kw1Var.a() ? 1 : (kw1Var.getUserConfig().e() == kw1Var.a() ? 0 : -1)) == 0 ? 3 : 0, kw1Var.getCurrentAccount(), kw1Var.getResourceProvider(), vf2Var.getContext(), vf2Var.a);
                    uf2Var.n1 = 1.0f;
                    uf2Var.setWillNotDraw(false);
                    vf2Var.b = uf2Var;
                    int M = bm.M(4.0f) + (kh6.a0 ? (byte) 0 : b3);
                    int M2 = bm.M(4.0f);
                    int M3 = bm.M(4.0f);
                    if (!kh6.a0) {
                        b3 = 0;
                    }
                    uf2Var.setPadding(M, M2, M3 + b3, bm.M(b2));
                    vf2Var.b.setDelegate(new fid(vf2Var, (byte) 22));
                    vf2Var.b.setClipChildren(false);
                    vf2Var.b.setClipToPadding(false);
                    vf2Var.addView(vf2Var.b, k1f.e(-2, b2 + 70, 5));
                }
                vf2Var.c(false);
                if (!vf2Var.b.isEnabled()) {
                    vf2Var.y = false;
                    vf2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    vf2Var.y = true;
                    vf2Var.b.m(vf2Var.e, kw1Var.s8, true);
                    vf2Var.b.p(false);
                    break;
                }
        }
    }
}
