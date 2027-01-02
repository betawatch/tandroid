// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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
                    yh5 yh5Var = a1Var.x2;
                    if (yh5Var != null) {
                        yh5Var.f(true);
                        a1Var.x2 = null;
                    }
                    yh5 yh5Var2 = new yh5(a1Var.getContext(), 1);
                    a1Var.x2 = yh5Var2;
                    yh5Var2.t();
                    a1Var.x2.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                    a1Var.x2.s(20.0f);
                    a1Var.x2.u(pm.M(12.0f), pm.M(4.0f), eve.q1(0.25f, -16777216));
                    a1Var.x2.v(md6.M0(2131754997, null));
                    if (im2.h(eve.u0(eve.X5, a1Var.K0)) < 0.5d) {
                        a1Var.x2.i(956301311);
                        yh5 yh5Var3 = a1Var.x2;
                        yh5Var3.L.u(-1);
                        yh5Var3.N.setColor(-1);
                        a1Var.x2.u(pm.M(12.0f), pm.M(4.0f), eve.q1(0.12f, -16777216));
                    }
                    a1Var.x2.p(0.5f, 0.0f);
                    yh5 yh5Var4 = a1Var.x2;
                    yh5Var4.d = 8000L;
                    a1Var.b.addView(yh5Var4, f2i.d(-1, 200.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
                    a1Var.x2.y();
                    a1Var.f1(true);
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
                pm.J3(a1Var.w2.d);
                break;
            default:
                a1Var.i1(0, 0, false);
                a1Var.dismiss();
                break;
        }
    }
}
