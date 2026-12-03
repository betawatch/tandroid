// default package

import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class iu extends k11 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public iu(mv1 mv1Var, u87 u87Var, md2 md2Var) {
        this.g = mv1Var;
        this.e = u87Var;
        this.f = md2Var;
    }

    @Override // k11
    public final void b() {
        switch (this.d) {
            case 0:
                tm5 tm5Var = (tm5) this.e;
                tm5Var.c.m(tm5Var.w, true);
                View view = tm5Var.s;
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

    @Override // k11
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    pl.f3(new bq1(((mv1) this.g).a, (byte) 7), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // k11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                pa6 pa6Var = (pa6) obj3;
                tm5 tm5Var = (tm5) obj2;
                tm5Var.getClass();
                la6 la6Var = tm5Var.c;
                ow owVar = (ow) obj;
                tm5Var.s = owVar != null ? owVar.b : null;
                la6Var.m(tm5Var.w, true);
                if (owVar != null) {
                    tm5Var.w = la6.j(owVar.d, pa6Var.i, 0.0f);
                    int w0 = wtb.w0(null, wtb.Ce, false);
                    tm5Var.w.g(wtb.p1(0.8f, w0), wtb.p1(1.3f, w0), wtb.p1(1.0f, w0), wtb.p1(4.0f, w0));
                    tm5Var.w.x.setStrokeWidth(pl.O(1.25f));
                    la6Var.b(tm5Var.w, owVar);
                }
                View view = tm5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                cw1 cw1Var = ((mv1) obj3).a;
                cw1Var.pc = ((u87) obj2).f1();
                cw1Var.qc = 0;
                cw1Var.rc = null;
                ((md2) obj).invalidate();
                break;
        }
    }

    public iu(tm5 tm5Var, ow owVar, pa6 pa6Var) {
        this.e = tm5Var;
        this.f = owVar;
        this.g = pa6Var;
    }
}
