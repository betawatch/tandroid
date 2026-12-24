// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class u72 {
    public static final ro i = new ro("headerAlpha", (byte) 9);
    public final a a;
    public final v4b b;
    public final n4a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public u72(a aVar, v4b v4bVar, n4a n4aVar) {
        this.a = aVar;
        this.b = v4bVar;
        this.c = n4aVar;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        v4b v4bVar = this.b;
        v4bVar.setAlpha(max);
        v4bVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            a52 a52Var = (a52) this.c.b;
            if (f == 0.0f) {
                o42 o42Var = a52Var.L1;
                if (o42Var == null) {
                    o42Var = a52Var.K1;
                }
                a52Var.p1(o42Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                a52Var.E(true);
            }
            j42 j42Var = a52Var.d;
            u32 u32Var = a52Var.P1;
            u32 u32Var2 = a52Var.E2;
            if (j42Var != null) {
                j42Var.invalidate();
            }
            if (u32Var != null && u32Var2 != null) {
                Object tag = u32Var.getTag();
                o42 o42Var2 = a52Var.K1;
                if (tag == null) {
                    if (o42Var2 == null || o42Var2.X()) {
                        u32Var2.setAlpha(1.0f - f);
                        u32Var2.setTranslationY(cn.M(44.0f) * f);
                    }
                    u32Var.setTranslationY(cn.M(48.0f) * f);
                } else if (o42Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (u32Var2.getAlpha() != f3) {
                        u32Var2.setAlpha(f3);
                    }
                }
            }
            t72 t72Var = a52Var.F1;
            if (t72Var == null || a52Var.K1 != t72Var) {
                return;
            }
            t72Var.invalidate();
        }
    }
}
