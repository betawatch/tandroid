// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1 b;

    public /* synthetic */ a(a1 a1Var, byte b) {
        this.a = b;
        this.b = a1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        a1 a1Var = this.b;
        switch (b) {
            case 0:
                z0 z0Var = a1Var.t2;
                if (z0Var == null || z0Var.getSelectedTone() == null) {
                    pr5 pr5Var = a1Var.x2;
                    if (pr5Var != null) {
                        pr5Var.f(true);
                        a1Var.x2 = null;
                    }
                    pr5 pr5Var2 = new pr5(a1Var.getContext(), 1);
                    a1Var.x2 = pr5Var2;
                    pr5Var2.t();
                    a1Var.x2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                    a1Var.x2.s(20.0f);
                    a1Var.x2.u(cm.M(12.0f), cm.M(4.0f), j6c.p1(0.25f, -16777216));
                    a1Var.x2.v(on6.M0(2131754997, null));
                    if (lq2.h(j6c.u0(j6c.X5, a1Var.K0)) < 0.5d) {
                        a1Var.x2.i(956301311);
                        pr5 pr5Var3 = a1Var.x2;
                        pr5Var3.L.u(-1);
                        pr5Var3.N.setColor(-1);
                        a1Var.x2.u(cm.M(12.0f), cm.M(4.0f), j6c.p1(0.12f, -16777216));
                    }
                    a1Var.x2.p(0.5f, 0.0f);
                    pr5 pr5Var4 = a1Var.x2;
                    pr5Var4.d = 8000L;
                    a1Var.b.addView(pr5Var4, zdf.d(-1, 200.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
                    a1Var.x2.x();
                    a1Var.e1(true);
                    a1Var.m1.getViewTreeObserver().addOnPreDrawListener(new y(a1Var, a1Var.x2, b2));
                    break;
                }
                break;
            case 1:
                if (!a1Var.G2) {
                    a1Var.z2.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (a1Var.G2) {
                    a1Var.y2.setVisibility(8);
                    break;
                }
                break;
            case 3:
                cm.H3(a1Var.w2.d);
                break;
            default:
                a1Var.h1(0, 0, false);
                a1Var.dismiss();
                break;
        }
    }
}
