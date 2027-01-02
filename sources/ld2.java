// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ld2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nd2 b;

    public /* synthetic */ ld2(nd2 nd2Var, byte b) {
        this.a = b;
        this.b = nd2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nd2 nd2Var = this.b;
        switch (b) {
            case 0:
                nd2Var.c(true);
                break;
            default:
                nd2Var.e = nd2Var.b();
                byte b2 = nd2Var.f;
                byte b3 = nd2Var.h;
                ku1 ku1Var = nd2Var.a;
                if (nd2Var.b == null) {
                    md2 md2Var = new md2((ku1Var.getUserConfig().e() > ku1Var.a() ? 1 : (ku1Var.getUserConfig().e() == ku1Var.a() ? 0 : -1)) == 0 ? 3 : 0, ku1Var.getCurrentAccount(), ku1Var.getResourceProvider(), nd2Var.getContext(), nd2Var.a);
                    md2Var.q1 = 1.0f;
                    md2Var.setWillNotDraw(false);
                    nd2Var.b = md2Var;
                    int M = pm.M(4.0f) + (md6.a0 ? (byte) 0 : b3);
                    int M2 = pm.M(4.0f);
                    int M3 = pm.M(4.0f);
                    if (!md6.a0) {
                        b3 = 0;
                    }
                    md2Var.setPadding(M, M2, M3 + b3, pm.M(b2));
                    nd2Var.b.setDelegate(new mm9(nd2Var, (byte) 24));
                    nd2Var.b.setClipChildren(false);
                    nd2Var.b.setClipToPadding(false);
                    nd2Var.addView(nd2Var.b, f2i.e(-2, b2 + 70, 5));
                }
                nd2Var.c(false);
                if (!nd2Var.b.isEnabled()) {
                    nd2Var.y = false;
                    nd2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    nd2Var.y = true;
                    nd2Var.b.m(nd2Var.e, ku1Var.y8, true);
                    nd2Var.b.p(false);
                    break;
                }
        }
    }
}
