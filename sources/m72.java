// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class m72 {
    public static final po i = new po("headerAlpha", (byte) 9);
    public final a a;
    public final o3b b;
    public final h3a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public m72(a aVar, o3b o3bVar, h3a h3aVar) {
        this.a = aVar;
        this.b = o3bVar;
        this.c = h3aVar;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        o3b o3bVar = this.b;
        o3bVar.setAlpha(max);
        o3bVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            s42 s42Var = (s42) this.c.b;
            if (f == 0.0f) {
                g42 g42Var = s42Var.L1;
                if (g42Var == null) {
                    g42Var = s42Var.K1;
                }
                s42Var.p1(g42Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                s42Var.D(true);
            }
            b42 b42Var = s42Var.d;
            m32 m32Var = s42Var.P1;
            m32 m32Var2 = s42Var.E2;
            if (b42Var != null) {
                b42Var.invalidate();
            }
            if (m32Var != null && m32Var2 != null) {
                Object tag = m32Var.getTag();
                g42 g42Var2 = s42Var.K1;
                if (tag == null) {
                    if (g42Var2 == null || g42Var2.X()) {
                        m32Var2.setAlpha(1.0f - f);
                        m32Var2.setTranslationY(an.M(44.0f) * f);
                    }
                    m32Var.setTranslationY(an.M(48.0f) * f);
                } else if (g42Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (m32Var2.getAlpha() != f3) {
                        m32Var2.setAlpha(f3);
                    }
                }
            }
            l72 l72Var = s42Var.F1;
            if (l72Var == null || s42Var.K1 != l72Var) {
                return;
            }
            l72Var.invalidate();
        }
    }
}
