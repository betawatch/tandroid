// default package

import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class hu extends j11 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public hu(lv1 lv1Var, s87 s87Var, ld2 ld2Var) {
        this.g = lv1Var;
        this.e = s87Var;
        this.f = ld2Var;
    }

    @Override // j11
    public final void b() {
        switch (this.d) {
            case 0:
                rm5 rm5Var = (rm5) this.e;
                rm5Var.c.m(rm5Var.w, true);
                View view = rm5Var.s;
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

    @Override // j11
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    ol.e3(new aq1(((lv1) this.g).a, (byte) 7), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // j11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                na6 na6Var = (na6) obj3;
                rm5 rm5Var = (rm5) obj2;
                rm5Var.getClass();
                ja6 ja6Var = rm5Var.c;
                nw nwVar = (nw) obj;
                rm5Var.s = nwVar != null ? nwVar.b : null;
                ja6Var.m(rm5Var.w, true);
                if (nwVar != null) {
                    rm5Var.w = ja6.j(nwVar.d, na6Var.i, 0.0f);
                    int w0 = wtb.w0(null, wtb.Ce, false);
                    rm5Var.w.g(wtb.p1(0.8f, w0), wtb.p1(1.3f, w0), wtb.p1(1.0f, w0), wtb.p1(4.0f, w0));
                    rm5Var.w.x.setStrokeWidth(ol.O(1.25f));
                    ja6Var.b(rm5Var.w, nwVar);
                }
                View view = rm5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                bw1 bw1Var = ((lv1) obj3).a;
                bw1Var.pc = ((s87) obj2).e1();
                bw1Var.qc = 0;
                bw1Var.rc = null;
                ((ld2) obj).invalidate();
                break;
        }
    }

    public hu(rm5 rm5Var, nw nwVar, na6 na6Var) {
        this.e = rm5Var;
        this.f = nwVar;
        this.g = na6Var;
    }
}
