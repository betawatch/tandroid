// default package

import android.view.View;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class su extends r11 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public su(jv1 jv1Var, fc7 fc7Var, yd2 yd2Var) {
        this.g = jv1Var;
        this.e = fc7Var;
        this.f = yd2Var;
    }

    @Override // r11
    public final void b() {
        switch (this.d) {
            case 0:
                up5 up5Var = (up5) this.e;
                up5Var.c.m(up5Var.w, true);
                View view = up5Var.s;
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

    @Override // r11
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    bm.h3(new eq1(((jv1) this.g).a, (byte) 9), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // r11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                vd6 vd6Var = (vd6) obj3;
                up5 up5Var = (up5) obj2;
                up5Var.getClass();
                rd6 rd6Var = up5Var.c;
                yw ywVar = (yw) obj;
                up5Var.s = ywVar != null ? ywVar.b : null;
                rd6Var.m(up5Var.w, true);
                if (ywVar != null) {
                    up5Var.w = rd6.j(ywVar.d, vd6Var.i, 0.0f);
                    int v0 = p0c.v0(null, p0c.we, false);
                    up5Var.w.h(p0c.p1(0.8f, v0), p0c.p1(1.3f, v0), p0c.p1(1.0f, v0), p0c.p1(4.0f, v0));
                    up5Var.w.x.setStrokeWidth(bm.O(1.25f));
                    rd6Var.b(up5Var.w, ywVar);
                }
                View view = up5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                zv1 zv1Var = ((jv1) obj3).a;
                zv1Var.Ac = ((fc7) obj2).i1();
                zv1Var.Bc = 0;
                zv1Var.Cc = null;
                ((yd2) obj).invalidate();
                break;
        }
    }

    public su(up5 up5Var, yw ywVar, vd6 vd6Var) {
        this.e = up5Var;
        this.f = ywVar;
        this.g = vd6Var;
    }
}
