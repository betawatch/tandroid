// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi2 b;

    public /* synthetic */ fi2(hi2 hi2Var, byte b) {
        this.a = b;
        this.b = hi2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hi2 hi2Var = this.b;
        switch (b) {
            case 0:
                hi2Var.c(true);
                break;
            default:
                hi2Var.e = hi2Var.b();
                byte b2 = hi2Var.f;
                byte b3 = hi2Var.h;
                wx1 wx1Var = hi2Var.a;
                if (hi2Var.b == null) {
                    gi2 gi2Var = new gi2((wx1Var.getUserConfig().e() > wx1Var.a() ? 1 : (wx1Var.getUserConfig().e() == wx1Var.a() ? 0 : -1)) == 0 ? 3 : 0, wx1Var.getCurrentAccount(), wx1Var.getResourceProvider(), hi2Var.getContext(), hi2Var.a);
                    gi2Var.q1 = 1.0f;
                    gi2Var.setWillNotDraw(false);
                    hi2Var.b = gi2Var;
                    int M = cn.M(4.0f) + (uo6.a0 ? (byte) 0 : b3);
                    int M2 = cn.M(4.0f);
                    int M3 = cn.M(4.0f);
                    if (!uo6.a0) {
                        b3 = 0;
                    }
                    gi2Var.setPadding(M, M2, M3 + b3, cn.M(b2));
                    hi2Var.b.setDelegate(new bw6(hi2Var));
                    hi2Var.b.setClipChildren(false);
                    hi2Var.b.setClipToPadding(false);
                    hi2Var.addView(hi2Var.b, eff.e(-2, b2 + 70, 5));
                }
                hi2Var.c(false);
                if (!hi2Var.b.isEnabled()) {
                    hi2Var.y = false;
                    hi2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    hi2Var.y = true;
                    hi2Var.b.m(hi2Var.e, wx1Var.x8, true);
                    hi2Var.b.p(false);
                    break;
                }
        }
    }
}
