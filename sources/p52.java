// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class p52 {
    public static final pn i = new pn("headerAlpha", (byte) 9);
    public final a a;
    public final dxa b;
    public final vx9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public p52(a aVar, dxa dxaVar, vx9 vx9Var) {
        this.a = aVar;
        this.b = dxaVar;
        this.c = vx9Var;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        dxa dxaVar = this.b;
        dxaVar.setAlpha(max);
        dxaVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            u22 u22Var = (u22) this.c.b;
            if (f == 0.0f) {
                i22 i22Var = u22Var.I1;
                if (i22Var == null) {
                    i22Var = u22Var.H1;
                }
                u22Var.p1(i22Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                u22Var.E(true);
            }
            d22 d22Var = u22Var.d;
            o12 o12Var = u22Var.M1;
            o12 o12Var2 = u22Var.B2;
            if (d22Var != null) {
                d22Var.invalidate();
            }
            if (o12Var != null && o12Var2 != null) {
                Object tag = o12Var.getTag();
                i22 i22Var2 = u22Var.H1;
                if (tag == null) {
                    if (i22Var2 == null || i22Var2.X()) {
                        o12Var2.setAlpha(1.0f - f);
                        o12Var2.setTranslationY(bm.M(44.0f) * f);
                    }
                    o12Var.setTranslationY(bm.M(48.0f) * f);
                } else if (i22Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (o12Var2.getAlpha() != f3) {
                        o12Var2.setAlpha(f3);
                    }
                }
            }
            o52 o52Var = u22Var.C1;
            if (o52Var == null || u22Var.H1 != o52Var) {
                return;
            }
            o52Var.invalidate();
        }
    }
}
