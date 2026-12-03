// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class r52 {
    public static final dn i = new dn("headerAlpha", (byte) 9);
    public final a a;
    public final bra b;
    public final ls9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public r52(a aVar, bra braVar, ls9 ls9Var) {
        this.a = aVar;
        this.b = braVar;
        this.c = ls9Var;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        bra braVar = this.b;
        braVar.setAlpha(max);
        braVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            x22 x22Var = (x22) this.c.b;
            if (f == 0.0f) {
                l22 l22Var = x22Var.I1;
                if (l22Var == null) {
                    l22Var = x22Var.H1;
                }
                x22Var.p1(l22Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                x22Var.E(true);
            }
            g22 g22Var = x22Var.d;
            r12 r12Var = x22Var.M1;
            r12 r12Var2 = x22Var.B2;
            if (g22Var != null) {
                g22Var.invalidate();
            }
            if (r12Var != null && r12Var2 != null) {
                Object tag = r12Var.getTag();
                l22 l22Var2 = x22Var.H1;
                if (tag == null) {
                    if (l22Var2 == null || l22Var2.X()) {
                        r12Var2.setAlpha(1.0f - f);
                        r12Var2.setTranslationY(pl.M(44.0f) * f);
                    }
                    r12Var.setTranslationY(pl.M(48.0f) * f);
                } else if (l22Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (r12Var2.getAlpha() != f3) {
                        r12Var2.setAlpha(f3);
                    }
                }
            }
            q52 q52Var = x22Var.C1;
            if (q52Var == null || x22Var.H1 != q52Var) {
                return;
            }
            q52Var.invalidate();
        }
    }
}
