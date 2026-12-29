// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class o52 {
    public static final bo i = new bo("headerAlpha", (byte) 9);
    public final a a;
    public final gva b;
    public final sw9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public o52(a aVar, gva gvaVar, sw9 sw9Var) {
        this.a = aVar;
        this.b = gvaVar;
        this.c = sw9Var;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        gva gvaVar = this.b;
        gvaVar.setAlpha(max);
        gvaVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            w22 w22Var = (w22) this.c.b;
            if (f == 0.0f) {
                k22 k22Var = w22Var.L1;
                if (k22Var == null) {
                    k22Var = w22Var.K1;
                }
                w22Var.p1(k22Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                w22Var.D(true);
            }
            g22 g22Var = w22Var.d;
            t12 t12Var = w22Var.P1;
            t12 t12Var2 = w22Var.E2;
            if (g22Var != null) {
                g22Var.invalidate();
            }
            if (t12Var != null && t12Var2 != null) {
                Object tag = t12Var.getTag();
                k22 k22Var2 = w22Var.K1;
                if (tag == null) {
                    if (k22Var2 == null || k22Var2.Y()) {
                        t12Var2.setAlpha(1.0f - f);
                        t12Var2.setTranslationY(nm.M(44.0f) * f);
                    }
                    t12Var.setTranslationY(nm.M(48.0f) * f);
                } else if (k22Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (t12Var2.getAlpha() != f3) {
                        t12Var2.setAlpha(f3);
                    }
                }
            }
            n52 n52Var = w22Var.F1;
            if (n52Var == null || w22Var.K1 != n52Var) {
                return;
            }
            n52Var.invalidate();
        }
    }
}
