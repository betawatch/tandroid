// default package

import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class su extends u11 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public su(qv1 qv1Var, ab7 ab7Var, yd2 yd2Var) {
        this.g = qv1Var;
        this.e = ab7Var;
        this.f = yd2Var;
    }

    @Override // u11
    public final void b() {
        switch (this.d) {
            case 0:
                gp5 gp5Var = (gp5) this.e;
                gp5Var.c.m(gp5Var.w, true);
                View view = gp5Var.s;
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
                    bm.g3(new iq1(((qv1) this.g).a, (byte) 8), 250L);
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
                gd6 gd6Var = (gd6) obj3;
                gp5 gp5Var = (gp5) obj2;
                gp5Var.getClass();
                cd6 cd6Var = gp5Var.c;
                yw ywVar = (yw) obj;
                gp5Var.s = ywVar != null ? ywVar.b : null;
                cd6Var.m(gp5Var.w, true);
                if (ywVar != null) {
                    gp5Var.w = cd6.j(ywVar.d, gd6Var.i, 0.0f);
                    int v0 = cyb.v0(null, cyb.we, false);
                    gp5Var.w.h(cyb.p1(0.8f, v0), cyb.p1(1.3f, v0), cyb.p1(1.0f, v0), cyb.p1(4.0f, v0));
                    gp5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    cd6Var.b(gp5Var.w, ywVar);
                }
                View view = gp5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                gw1 gw1Var = ((qv1) obj3).a;
                gw1Var.xc = ((ab7) obj2).f1();
                gw1Var.yc = 0;
                gw1Var.zc = null;
                ((yd2) obj).invalidate();
                break;
        }
    }

    public su(gp5 gp5Var, yw ywVar, gd6 gd6Var) {
        this.e = gp5Var;
        this.f = ywVar;
        this.g = gd6Var;
    }
}
