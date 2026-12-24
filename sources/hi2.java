// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hi2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ji2 b;

    public /* synthetic */ hi2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ji2 ji2Var = this.b;
        switch (b) {
            case 0:
                ji2Var.c(true);
                break;
            default:
                ji2Var.e = ji2Var.b();
                byte b2 = ji2Var.f;
                byte b3 = ji2Var.h;
                yx1 yx1Var = ji2Var.a;
                if (ji2Var.b == null) {
                    ii2 ii2Var = new ii2((yx1Var.getUserConfig().e() > yx1Var.a() ? 1 : (yx1Var.getUserConfig().e() == yx1Var.a() ? 0 : -1)) == 0 ? 3 : 0, yx1Var.getCurrentAccount(), yx1Var.getResourceProvider(), ji2Var.getContext(), ji2Var.a);
                    ii2Var.q1 = 1.0f;
                    ii2Var.setWillNotDraw(false);
                    ji2Var.b = ii2Var;
                    int M = cn.M(4.0f) + (xo6.a0 ? (byte) 0 : b3);
                    int M2 = cn.M(4.0f);
                    int M3 = cn.M(4.0f);
                    if (!xo6.a0) {
                        b3 = 0;
                    }
                    ii2Var.setPadding(M, M2, M3 + b3, cn.M(b2));
                    ji2Var.b.setDelegate(new ew6(ji2Var));
                    ji2Var.b.setClipChildren(false);
                    ji2Var.b.setClipToPadding(false);
                    ji2Var.addView(ji2Var.b, mgf.e(-2, b2 + 70, 5));
                }
                ji2Var.c(false);
                if (!ji2Var.b.isEnabled()) {
                    ji2Var.y = false;
                    ji2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    ji2Var.y = true;
                    ji2Var.b.m(ji2Var.e, yx1Var.x8, true);
                    ji2Var.b.p(false);
                    break;
                }
        }
    }
}
