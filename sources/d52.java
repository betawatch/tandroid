// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class d52 {
    public static final pm i = new pm("headerAlpha", (byte) 9);
    public final a a;
    public final kqa b;
    public final tr9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public d52(a aVar, kqa kqaVar, tr9 tr9Var) {
        this.a = aVar;
        this.b = kqaVar;
        this.c = tr9Var;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        kqa kqaVar = this.b;
        kqaVar.setAlpha(max);
        kqaVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            j22 j22Var = (j22) this.c.b;
            if (f == 0.0f) {
                x12 x12Var = j22Var.I1;
                if (x12Var == null) {
                    x12Var = j22Var.H1;
                }
                j22Var.p1(x12Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                j22Var.F(true);
            }
            s12 s12Var = j22Var.d;
            d12 d12Var = j22Var.M1;
            d12 d12Var2 = j22Var.B2;
            if (s12Var != null) {
                s12Var.invalidate();
            }
            if (d12Var != null && d12Var2 != null) {
                Object tag = d12Var.getTag();
                x12 x12Var2 = j22Var.H1;
                if (tag == null) {
                    if (x12Var2 == null || x12Var2.X()) {
                        d12Var2.setAlpha(1.0f - f);
                        d12Var2.setTranslationY(gl.M(44.0f) * f);
                    }
                    d12Var.setTranslationY(gl.M(48.0f) * f);
                } else if (x12Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (d12Var2.getAlpha() != f3) {
                        d12Var2.setAlpha(f3);
                    }
                }
            }
            c52 c52Var = j22Var.C1;
            if (c52Var == null || j22Var.H1 != c52Var) {
                return;
            }
            c52Var.invalidate();
        }
    }
}
