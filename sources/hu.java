// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class hu extends j11 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public hu(lv1 lv1Var, t87 t87Var, ld2 ld2Var) {
        this.g = lv1Var;
        this.e = t87Var;
        this.f = ld2Var;
    }

    @Override // j11
    public final void b() {
        switch (this.d) {
            case 0:
                sm5 sm5Var = (sm5) this.e;
                sm5Var.c.m(sm5Var.w, true);
                View view = sm5Var.s;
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
                oa6 oa6Var = (oa6) obj3;
                sm5 sm5Var = (sm5) obj2;
                sm5Var.getClass();
                ka6 ka6Var = sm5Var.c;
                nw nwVar = (nw) obj;
                sm5Var.s = nwVar != null ? nwVar.b : null;
                ka6Var.m(sm5Var.w, true);
                if (nwVar != null) {
                    sm5Var.w = ka6.j(nwVar.d, oa6Var.i, 0.0f);
                    int w0 = xtb.w0(null, xtb.Ce, false);
                    sm5Var.w.g(xtb.p1(0.8f, w0), xtb.p1(1.3f, w0), xtb.p1(1.0f, w0), xtb.p1(4.0f, w0));
                    sm5Var.w.x.setStrokeWidth(ol.O(1.25f));
                    ka6Var.b(sm5Var.w, nwVar);
                }
                View view = sm5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                bw1 bw1Var = ((lv1) obj3).a;
                bw1Var.pc = ((t87) obj2).e1();
                bw1Var.qc = 0;
                bw1Var.rc = null;
                ((ld2) obj).invalidate();
                break;
        }
    }

    public hu(sm5 sm5Var, nw nwVar, oa6 oa6Var) {
        this.e = sm5Var;
        this.f = nwVar;
        this.g = oa6Var;
    }
}
