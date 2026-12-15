// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class su extends u11 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public su(qv1 qv1Var, db7 db7Var, yd2 yd2Var) {
        this.g = qv1Var;
        this.e = db7Var;
        this.f = yd2Var;
    }

    @Override // u11
    public final void b() {
        switch (this.d) {
            case 0:
                jp5 jp5Var = (jp5) this.e;
                jp5Var.c.m(jp5Var.w, true);
                View view = jp5Var.s;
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
                jd6 jd6Var = (jd6) obj3;
                jp5 jp5Var = (jp5) obj2;
                jp5Var.getClass();
                fd6 fd6Var = jp5Var.c;
                yw ywVar = (yw) obj;
                jp5Var.s = ywVar != null ? ywVar.b : null;
                fd6Var.m(jp5Var.w, true);
                if (ywVar != null) {
                    jp5Var.w = fd6.j(ywVar.d, jd6Var.i, 0.0f);
                    int v0 = gyb.v0(null, gyb.we, false);
                    jp5Var.w.h(gyb.p1(0.8f, v0), gyb.p1(1.3f, v0), gyb.p1(1.0f, v0), gyb.p1(4.0f, v0));
                    jp5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    fd6Var.b(jp5Var.w, ywVar);
                }
                View view = jp5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                gw1 gw1Var = ((qv1) obj3).a;
                gw1Var.xc = ((db7) obj2).f1();
                gw1Var.yc = 0;
                gw1Var.zc = null;
                ((yd2) obj).invalidate();
                break;
        }
    }

    public su(jp5 jp5Var, yw ywVar, jd6 jd6Var) {
        this.e = jp5Var;
        this.f = ywVar;
        this.g = jd6Var;
    }
}
