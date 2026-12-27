// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
                    ls5 ls5Var = a1Var.x2;
                    if (ls5Var != null) {
                        ls5Var.f(true);
                        a1Var.x2 = null;
                    }
                    ls5 ls5Var2 = new ls5(a1Var.getContext(), 1);
                    a1Var.x2 = ls5Var2;
                    ls5Var2.t();
                    a1Var.x2.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                    a1Var.x2.s(20.0f);
                    a1Var.x2.u(an.M(12.0f), an.M(4.0f), fqd.q1(0.25f, -16777216));
                    a1Var.x2.v(oo6.M0(2131754997, null));
                    if (fr2.h(fqd.u0(fqd.X5, a1Var.K0)) < 0.5d) {
                        a1Var.x2.i(956301311);
                        ls5 ls5Var3 = a1Var.x2;
                        ls5Var3.L.u(-1);
                        ls5Var3.N.setColor(-1);
                        a1Var.x2.u(an.M(12.0f), an.M(4.0f), fqd.q1(0.12f, -16777216));
                    }
                    a1Var.x2.p(0.5f, 0.0f);
                    ls5 ls5Var4 = a1Var.x2;
                    ls5Var4.d = 8000L;
                    a1Var.b.addView(ls5Var4, hyg.d(-1, 200.0f, 55, 0.0f, 0.0f, 0.0f, 0.0f));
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
                an.J3(a1Var.w2.d);
                break;
            default:
                a1Var.i1(0, 0, false);
                a1Var.dismiss();
                break;
        }
    }
}
