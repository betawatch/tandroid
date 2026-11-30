// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe2 b;

    public /* synthetic */ ce2(fe2 fe2Var, byte b) {
        this.a = b;
        this.b = fe2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fe2 fe2Var = this.b;
        switch (b) {
            case 0:
                fe2Var.c(true);
                break;
            default:
                fe2Var.e = fe2Var.b();
                byte b2 = fe2Var.f;
                byte b3 = fe2Var.h;
                cv1 cv1Var = fe2Var.a;
                if (fe2Var.b == null) {
                    de2 de2Var = new de2((cv1Var.getUserConfig().e() > cv1Var.a() ? 1 : (cv1Var.getUserConfig().e() == cv1Var.a() ? 0 : -1)) == 0 ? 3 : 0, cv1Var.getCurrentAccount(), cv1Var.getResourceProvider(), fe2Var.getContext(), fe2Var.a);
                    de2Var.n1 = 1.0f;
                    de2Var.setWillNotDraw(false);
                    fe2Var.b = de2Var;
                    int M = gl.M(4.0f) + (sc6.a0 ? (byte) 0 : b3);
                    int M2 = gl.M(4.0f);
                    int M3 = gl.M(4.0f);
                    if (!sc6.a0) {
                        b3 = 0;
                    }
                    de2Var.setPadding(M, M2, M3 + b3, gl.M(b2));
                    fe2Var.b.setDelegate(new wj6(fe2Var, (byte) 19));
                    fe2Var.b.setClipChildren(false);
                    fe2Var.b.setClipToPadding(false);
                    fe2Var.addView(fe2Var.b, que.e(-2, b2 + 70, 5));
                }
                fe2Var.c(false);
                if (!fe2Var.b.isEnabled()) {
                    fe2Var.y = false;
                    fe2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    fe2Var.y = true;
                    fe2Var.b.m(fe2Var.e, cv1Var.r8, true);
                    fe2Var.b.p(false);
                    break;
                }
        }
    }
}
