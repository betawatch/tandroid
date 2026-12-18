// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gh2 b;

    public /* synthetic */ eh2(gh2 gh2Var, byte b) {
        this.a = b;
        this.b = gh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gh2 gh2Var = this.b;
        switch (b) {
            case 0:
                gh2Var.c(true);
                break;
            default:
                gh2Var.e = gh2Var.b();
                byte b2 = gh2Var.f;
                byte b3 = gh2Var.h;
                zw1 zw1Var = gh2Var.a;
                if (gh2Var.b == null) {
                    fh2 fh2Var = new fh2((zw1Var.getUserConfig().e() > zw1Var.a() ? 1 : (zw1Var.getUserConfig().e() == zw1Var.a() ? 0 : -1)) == 0 ? 3 : 0, zw1Var.getCurrentAccount(), zw1Var.getResourceProvider(), gh2Var.getContext(), gh2Var.a);
                    fh2Var.q1 = 1.0f;
                    fh2Var.setWillNotDraw(false);
                    gh2Var.b = fh2Var;
                    int M = cm.M(4.0f) + (on6.a0 ? (byte) 0 : b3);
                    int M2 = cm.M(4.0f);
                    int M3 = cm.M(4.0f);
                    if (!on6.a0) {
                        b3 = 0;
                    }
                    fh2Var.setPadding(M, M2, M3 + b3, cm.M(b2));
                    gh2Var.b.setDelegate(new uu6(gh2Var));
                    gh2Var.b.setClipChildren(false);
                    gh2Var.b.setClipToPadding(false);
                    gh2Var.addView(gh2Var.b, zdf.e(-2, b2 + 70, 5));
                }
                gh2Var.c(false);
                if (!gh2Var.b.isEnabled()) {
                    gh2Var.y = false;
                    gh2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    gh2Var.y = true;
                    gh2Var.b.m(gh2Var.e, zw1Var.v8, true);
                    gh2Var.b.p(false);
                    break;
                }
        }
    }
}
