// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class n72 {
    public static final po i = new po("headerAlpha", (byte) 9);
    public final a a;
    public final n4b b;
    public final g4a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public n72(a aVar, n4b n4bVar, g4a g4aVar) {
        this.a = aVar;
        this.b = n4bVar;
        this.c = g4aVar;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        n4b n4bVar = this.b;
        n4bVar.setAlpha(max);
        n4bVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            t42 t42Var = (t42) this.c.b;
            if (f == 0.0f) {
                h42 h42Var = t42Var.L1;
                if (h42Var == null) {
                    h42Var = t42Var.K1;
                }
                t42Var.p1(h42Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                t42Var.D(true);
            }
            c42 c42Var = t42Var.d;
            n32 n32Var = t42Var.P1;
            n32 n32Var2 = t42Var.E2;
            if (c42Var != null) {
                c42Var.invalidate();
            }
            if (n32Var != null && n32Var2 != null) {
                Object tag = n32Var.getTag();
                h42 h42Var2 = t42Var.K1;
                if (tag == null) {
                    if (h42Var2 == null || h42Var2.X()) {
                        n32Var2.setAlpha(1.0f - f);
                        n32Var2.setTranslationY(an.M(44.0f) * f);
                    }
                    n32Var.setTranslationY(an.M(48.0f) * f);
                } else if (h42Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (n32Var2.getAlpha() != f3) {
                        n32Var2.setAlpha(f3);
                    }
                }
            }
            m72 m72Var = t42Var.F1;
            if (m72Var == null || t42Var.K1 != m72Var) {
                return;
            }
            m72Var.invalidate();
        }
    }
}
