// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class q52 {
    public static final cn i = new cn("headerAlpha", (byte) 9);
    public final a a;
    public final bra b;
    public final ls9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public q52(a aVar, bra braVar, ls9 ls9Var) {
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
            w22 w22Var = (w22) this.c.b;
            if (f == 0.0f) {
                k22 k22Var = w22Var.I1;
                if (k22Var == null) {
                    k22Var = w22Var.H1;
                }
                w22Var.p1(k22Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                w22Var.E(true);
            }
            f22 f22Var = w22Var.d;
            q12 q12Var = w22Var.M1;
            q12 q12Var2 = w22Var.B2;
            if (f22Var != null) {
                f22Var.invalidate();
            }
            if (q12Var != null && q12Var2 != null) {
                Object tag = q12Var.getTag();
                k22 k22Var2 = w22Var.H1;
                if (tag == null) {
                    if (k22Var2 == null || k22Var2.X()) {
                        q12Var2.setAlpha(1.0f - f);
                        q12Var2.setTranslationY(ol.M(44.0f) * f);
                    }
                    q12Var.setTranslationY(ol.M(48.0f) * f);
                } else if (k22Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (q12Var2.getAlpha() != f3) {
                        q12Var2.setAlpha(f3);
                    }
                }
            }
            p52 p52Var = w22Var.C1;
            if (p52Var == null || w22Var.H1 != p52Var) {
                return;
            }
            p52Var.invalidate();
        }
    }
}
