// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class iu extends k11 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public iu(lv1 lv1Var, e97 e97Var, ld2 ld2Var) {
        this.g = lv1Var;
        this.e = e97Var;
        this.f = ld2Var;
    }

    @Override // k11
    public final void b() {
        switch (this.d) {
            case 0:
                an5 an5Var = (an5) this.e;
                an5Var.c.m(an5Var.w, true);
                View view = an5Var.s;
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
                    pl.f3(new bq1(((lv1) this.g).a, (byte) 8), 250L);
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
                za6 za6Var = (za6) obj3;
                an5 an5Var = (an5) obj2;
                an5Var.getClass();
                va6 va6Var = an5Var.c;
                ow owVar = (ow) obj;
                an5Var.s = owVar != null ? owVar.b : null;
                va6Var.m(an5Var.w, true);
                if (owVar != null) {
                    an5Var.w = va6.j(owVar.d, za6Var.i, 0.0f);
                    int w0 = lvb.w0(null, lvb.Ce, false);
                    an5Var.w.g(lvb.p1(0.8f, w0), lvb.p1(1.3f, w0), lvb.p1(1.0f, w0), lvb.p1(4.0f, w0));
                    an5Var.w.x.setStrokeWidth(pl.O(1.25f));
                    va6Var.b(an5Var.w, owVar);
                }
                View view = an5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                bw1 bw1Var = ((lv1) obj3).a;
                bw1Var.uc = ((e97) obj2).f1();
                bw1Var.vc = 0;
                bw1Var.wc = null;
                ((ld2) obj).invalidate();
                break;
        }
    }

    public iu(an5 an5Var, ow owVar, za6 za6Var) {
        this.e = an5Var;
        this.f = owVar;
        this.g = za6Var;
    }
}
