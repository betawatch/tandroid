// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class n52 {
    public static final bo i = new bo("headerAlpha", (byte) 9);
    public final a a;
    public final mta b;
    public final yu9 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public n52(a aVar, mta mtaVar, yu9 yu9Var) {
        this.a = aVar;
        this.b = mtaVar;
        this.c = yu9Var;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        mta mtaVar = this.b;
        mtaVar.setAlpha(max);
        mtaVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            v22 v22Var = (v22) this.c.b;
            if (f == 0.0f) {
                j22 j22Var = v22Var.L1;
                if (j22Var == null) {
                    j22Var = v22Var.K1;
                }
                v22Var.p1(j22Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                v22Var.D(true);
            }
            f22 f22Var = v22Var.d;
            s12 s12Var = v22Var.P1;
            s12 s12Var2 = v22Var.E2;
            if (f22Var != null) {
                f22Var.invalidate();
            }
            if (s12Var != null && s12Var2 != null) {
                Object tag = s12Var.getTag();
                j22 j22Var2 = v22Var.K1;
                if (tag == null) {
                    if (j22Var2 == null || j22Var2.X()) {
                        s12Var2.setAlpha(1.0f - f);
                        s12Var2.setTranslationY(nm.M(44.0f) * f);
                    }
                    s12Var.setTranslationY(nm.M(48.0f) * f);
                } else if (j22Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (s12Var2.getAlpha() != f3) {
                        s12Var2.setAlpha(f3);
                    }
                }
            }
            m52 m52Var = v22Var.F1;
            if (m52Var == null || v22Var.K1 != m52Var) {
                return;
            }
            m52Var.invalidate();
        }
    }
}
