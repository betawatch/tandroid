// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class s72 {
    public static final ro i = new ro("headerAlpha", (byte) 9);
    public final a a;
    public final v3b b;
    public final m3a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public s72(a aVar, v3b v3bVar, m3a m3aVar) {
        this.a = aVar;
        this.b = v3bVar;
        this.c = m3aVar;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        v3b v3bVar = this.b;
        v3bVar.setAlpha(max);
        v3bVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            y42 y42Var = (y42) this.c.b;
            if (f == 0.0f) {
                m42 m42Var = y42Var.L1;
                if (m42Var == null) {
                    m42Var = y42Var.K1;
                }
                y42Var.p1(m42Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                y42Var.E(true);
            }
            h42 h42Var = y42Var.d;
            s32 s32Var = y42Var.P1;
            s32 s32Var2 = y42Var.E2;
            if (h42Var != null) {
                h42Var.invalidate();
            }
            if (s32Var != null && s32Var2 != null) {
                Object tag = s32Var.getTag();
                m42 m42Var2 = y42Var.K1;
                if (tag == null) {
                    if (m42Var2 == null || m42Var2.X()) {
                        s32Var2.setAlpha(1.0f - f);
                        s32Var2.setTranslationY(cn.M(44.0f) * f);
                    }
                    s32Var.setTranslationY(cn.M(48.0f) * f);
                } else if (m42Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (s32Var2.getAlpha() != f3) {
                        s32Var2.setAlpha(f3);
                    }
                }
            }
            r72 r72Var = y42Var.F1;
            if (r72Var == null || y42Var.K1 != r72Var) {
                return;
            }
            r72Var.invalidate();
        }
    }
}
