// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ge2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie2 b;

    public /* synthetic */ ge2(ie2 ie2Var, byte b) {
        this.a = b;
        this.b = ie2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ie2 ie2Var = this.b;
        switch (b) {
            case 0:
                ie2Var.c(true);
                break;
            default:
                ie2Var.e = ie2Var.b();
                byte b2 = ie2Var.f;
                byte b3 = ie2Var.h;
                wu1 wu1Var = ie2Var.a;
                if (ie2Var.b == null) {
                    he2 he2Var = new he2((wu1Var.getUserConfig().e() > wu1Var.a() ? 1 : (wu1Var.getUserConfig().e() == wu1Var.a() ? 0 : -1)) == 0 ? 3 : 0, wu1Var.getCurrentAccount(), wu1Var.getResourceProvider(), ie2Var.getContext(), ie2Var.a);
                    he2Var.q1 = 1.0f;
                    he2Var.setWillNotDraw(false);
                    ie2Var.b = he2Var;
                    int M = pm.M(4.0f) + (rf6.a0 ? (byte) 0 : b3);
                    int M2 = pm.M(4.0f);
                    int M3 = pm.M(4.0f);
                    if (!rf6.a0) {
                        b3 = 0;
                    }
                    he2Var.setPadding(M, M2, M3 + b3, pm.M(b2));
                    ie2Var.b.setDelegate(new dig(ie2Var));
                    ie2Var.b.setClipChildren(false);
                    ie2Var.b.setClipToPadding(false);
                    ie2Var.addView(ie2Var.b, g2i.e(-2, b2 + 70, 5));
                }
                ie2Var.c(false);
                if (!ie2Var.b.isEnabled()) {
                    ie2Var.y = false;
                    ie2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    ie2Var.y = true;
                    ie2Var.b.m(ie2Var.e, wu1Var.y8, true);
                    ie2Var.b.p(false);
                    break;
                }
        }
    }
}
