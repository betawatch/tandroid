// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf2 b;

    public /* synthetic */ sf2(uf2 uf2Var, byte b) {
        this.a = b;
        this.b = uf2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uf2 uf2Var = this.b;
        switch (b) {
            case 0:
                uf2Var.c(true);
                break;
            default:
                uf2Var.e = uf2Var.b();
                byte b2 = uf2Var.f;
                byte b3 = uf2Var.h;
                hw1 hw1Var = uf2Var.a;
                if (uf2Var.b == null) {
                    tf2 tf2Var = new tf2((hw1Var.getUserConfig().e() > hw1Var.a() ? 1 : (hw1Var.getUserConfig().e() == hw1Var.a() ? 0 : -1)) == 0 ? 3 : 0, hw1Var.getCurrentAccount(), hw1Var.getResourceProvider(), uf2Var.getContext(), uf2Var.a);
                    tf2Var.n1 = 1.0f;
                    tf2Var.setWillNotDraw(false);
                    uf2Var.b = tf2Var;
                    int M = am.M(4.0f) + (jh6.a0 ? (byte) 0 : b3);
                    int M2 = am.M(4.0f);
                    int M3 = am.M(4.0f);
                    if (!jh6.a0) {
                        b3 = 0;
                    }
                    tf2Var.setPadding(M, M2, M3 + b3, am.M(b2));
                    uf2Var.b.setDelegate(new ou9(uf2Var, (byte) 24));
                    uf2Var.b.setClipChildren(false);
                    uf2Var.b.setClipToPadding(false);
                    uf2Var.addView(uf2Var.b, b1f.e(-2, b2 + 70, 5));
                }
                uf2Var.c(false);
                if (!uf2Var.b.isEnabled()) {
                    uf2Var.y = false;
                    uf2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    uf2Var.y = true;
                    uf2Var.b.m(uf2Var.e, hw1Var.s8, true);
                    uf2Var.b.p(false);
                    break;
                }
        }
    }
}
