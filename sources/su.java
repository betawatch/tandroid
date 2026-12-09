// default package

import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class su extends u11 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public su(uv1 uv1Var, pa7 pa7Var, vd2 vd2Var) {
        this.g = uv1Var;
        this.e = pa7Var;
        this.f = vd2Var;
    }

    @Override // u11
    public final void b() {
        switch (this.d) {
            case 0:
                ko5 ko5Var = (ko5) this.e;
                ko5Var.c.m(ko5Var.w, true);
                View view = ko5Var.s;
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
                    bm.g3(new mq1(((uv1) this.g).a, (byte) 8), 250L);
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
                jc6 jc6Var = (jc6) obj3;
                ko5 ko5Var = (ko5) obj2;
                ko5Var.getClass();
                fc6 fc6Var = ko5Var.c;
                yw ywVar = (yw) obj;
                ko5Var.s = ywVar != null ? ywVar.b : null;
                fc6Var.m(ko5Var.w, true);
                if (ywVar != null) {
                    ko5Var.w = fc6.j(ywVar.d, jc6Var.i, 0.0f);
                    int x0 = nwb.x0(null, nwb.Ce, false);
                    ko5Var.w.g(nwb.r1(0.8f, x0), nwb.r1(1.3f, x0), nwb.r1(1.0f, x0), nwb.r1(4.0f, x0));
                    ko5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    fc6Var.b(ko5Var.w, ywVar);
                }
                View view = ko5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                kw1 kw1Var = ((uv1) obj3).a;
                kw1Var.uc = ((pa7) obj2).f1();
                kw1Var.vc = 0;
                kw1Var.wc = null;
                ((vd2) obj).invalidate();
                break;
        }
    }

    public su(ko5 ko5Var, yw ywVar, jc6 jc6Var) {
        this.e = ko5Var;
        this.f = ywVar;
        this.g = jc6Var;
    }
}
