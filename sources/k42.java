// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class k42 {
    public static final eo i = new eo("headerAlpha", (byte) 9);
    public final a a;
    public final poa b;
    public final dig c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public k42(a aVar, poa poaVar, dig digVar) {
        this.a = aVar;
        this.b = poaVar;
        this.c = digVar;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        poa poaVar = this.b;
        poaVar.setAlpha(max);
        poaVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            s12 s12Var = (s12) this.c.a;
            if (f == 0.0f) {
                g12 g12Var = s12Var.L1;
                if (g12Var == null) {
                    g12Var = s12Var.K1;
                }
                s12Var.p1(g12Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                s12Var.D(true);
            }
            c12 c12Var = s12Var.d;
            p02 p02Var = s12Var.P1;
            p02 p02Var2 = s12Var.E2;
            if (c12Var != null) {
                c12Var.invalidate();
            }
            if (p02Var != null && p02Var2 != null) {
                Object tag = p02Var.getTag();
                g12 g12Var2 = s12Var.K1;
                if (tag == null) {
                    if (g12Var2 == null || g12Var2.X()) {
                        p02Var2.setAlpha(1.0f - f);
                        p02Var2.setTranslationY(pm.M(44.0f) * f);
                    }
                    p02Var.setTranslationY(pm.M(48.0f) * f);
                } else if (g12Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (p02Var2.getAlpha() != f3) {
                        p02Var2.setAlpha(f3);
                    }
                }
            }
            j42 j42Var = s12Var.F1;
            if (j42Var == null || s12Var.K1 != j42Var) {
                return;
            }
            j42Var.invalidate();
        }
    }
}
