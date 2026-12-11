// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ru extends u11 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public ru(rv1 rv1Var, ca7 ca7Var, td2 td2Var) {
        this.g = rv1Var;
        this.e = ca7Var;
        this.f = td2Var;
    }

    @Override // u11
    public final void b() {
        switch (this.d) {
            case 0:
                jo5 jo5Var = (jo5) this.e;
                jo5Var.c.m(jo5Var.w, true);
                View view = jo5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                c(false);
                break;
            default:
                super.b();
                break;
        }
    }

    @Override // u11
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    am.g3(new jq1(((rv1) this.g).a, (byte) 8), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // u11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                ic6 ic6Var = (ic6) obj3;
                jo5 jo5Var = (jo5) obj2;
                jo5Var.getClass();
                ec6 ec6Var = jo5Var.c;
                xw xwVar = (xw) obj;
                jo5Var.s = xwVar != null ? xwVar.b : null;
                ec6Var.m(jo5Var.w, true);
                if (xwVar != null) {
                    jo5Var.w = ec6.j(xwVar.d, ic6Var.i, 0.0f);
                    int x0 = jwb.x0(null, jwb.Ce, false);
                    jo5Var.w.g(jwb.r1(0.8f, x0), jwb.r1(1.3f, x0), jwb.r1(1.0f, x0), jwb.r1(4.0f, x0));
                    jo5Var.w.x.setStrokeWidth(am.O(1.25f));
                    ec6Var.b(jo5Var.w, xwVar);
                }
                View view = jo5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                hw1 hw1Var = ((rv1) obj3).a;
                hw1Var.yc = ((ca7) obj2).f1();
                hw1Var.zc = 0;
                hw1Var.Ac = null;
                ((td2) obj).invalidate();
                break;
        }
    }

    public ru(jo5 jo5Var, xw xwVar, ic6 ic6Var) {
        this.e = jo5Var;
        this.f = xwVar;
        this.g = ic6Var;
    }
}
