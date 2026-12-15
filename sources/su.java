// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class su extends u11 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public su(qv1 qv1Var, xa7 xa7Var, yd2 yd2Var) {
        this.g = qv1Var;
        this.e = xa7Var;
        this.f = yd2Var;
    }

    @Override // u11
    public final void b() {
        switch (this.d) {
            case 0:
                ep5 ep5Var = (ep5) this.e;
                ep5Var.c.m(ep5Var.w, true);
                View view = ep5Var.s;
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
                ed6 ed6Var = (ed6) obj3;
                ep5 ep5Var = (ep5) obj2;
                ep5Var.getClass();
                ad6 ad6Var = ep5Var.c;
                yw ywVar = (yw) obj;
                ep5Var.s = ywVar != null ? ywVar.b : null;
                ad6Var.m(ep5Var.w, true);
                if (ywVar != null) {
                    ep5Var.w = ad6.j(ywVar.d, ed6Var.i, 0.0f);
                    int v0 = vxb.v0(null, vxb.we, false);
                    ep5Var.w.h(vxb.p1(0.8f, v0), vxb.p1(1.3f, v0), vxb.p1(1.0f, v0), vxb.p1(4.0f, v0));
                    ep5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    ad6Var.b(ep5Var.w, ywVar);
                }
                View view = ep5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                gw1 gw1Var = ((qv1) obj3).a;
                gw1Var.xc = ((xa7) obj2).f1();
                gw1Var.yc = 0;
                gw1Var.zc = null;
                ((yd2) obj).invalidate();
                break;
        }
    }

    public su(ep5 ep5Var, yw ywVar, ed6 ed6Var) {
        this.e = ep5Var;
        this.f = ywVar;
        this.g = ed6Var;
    }
}
