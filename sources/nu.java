// default package

import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nu extends p11 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public nu(qv1 qv1Var, k97 k97Var, qd2 qd2Var) {
        this.g = qv1Var;
        this.e = k97Var;
        this.f = qd2Var;
    }

    @Override // p11
    public final void b() {
        switch (this.d) {
            case 0:
                gn5 gn5Var = (gn5) this.e;
                gn5Var.c.m(gn5Var.w, true);
                View view = gn5Var.s;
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

    @Override // p11
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    ul.f3(new hq1(((qv1) this.g).a, (byte) 8), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // p11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                eb6 eb6Var = (eb6) obj3;
                gn5 gn5Var = (gn5) obj2;
                gn5Var.getClass();
                ab6 ab6Var = gn5Var.c;
                tw twVar = (tw) obj;
                gn5Var.s = twVar != null ? twVar.b : null;
                ab6Var.m(gn5Var.w, true);
                if (twVar != null) {
                    gn5Var.w = ab6.j(twVar.d, eb6Var.i, 0.0f);
                    int x0 = svb.x0(null, svb.Ce, false);
                    gn5Var.w.g(svb.r1(0.8f, x0), svb.r1(1.3f, x0), svb.r1(1.0f, x0), svb.r1(4.0f, x0));
                    gn5Var.w.x.setStrokeWidth(ul.O(1.25f));
                    ab6Var.b(gn5Var.w, twVar);
                }
                View view = gn5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                gw1 gw1Var = ((qv1) obj3).a;
                gw1Var.uc = ((k97) obj2).f1();
                gw1Var.vc = 0;
                gw1Var.wc = null;
                ((qd2) obj).invalidate();
                break;
        }
    }

    public nu(gn5 gn5Var, tw twVar, eb6 eb6Var) {
        this.e = gn5Var;
        this.f = twVar;
        this.g = eb6Var;
    }
}
