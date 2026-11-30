// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e12 extends hb {
    public final /* synthetic */ f12 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e12(f12 f12Var, f12 f12Var2) {
        super(f12Var2);
        this.x = f12Var;
    }

    @Override // hb
    public final boolean b() {
        a34 a34Var;
        s12 s12Var = this.x.r0;
        if ((!s12Var.J || s12Var.r2) && s12Var.p3) {
            k12 k12Var = s12Var.v2;
            if (k12Var != s12Var.g2 && k12Var != s12Var.h2 && !s12Var.V0().m()) {
                return true;
            }
            k12 k12Var2 = s12Var.v2;
            h72 h72Var = s12Var.g2;
            if (k12Var2 == h72Var && ((a34Var = h72Var.F) == null || a34Var.getVisibility() != 0)) {
                return true;
            }
            k12 k12Var3 = s12Var.v2;
            h72 h72Var2 = s12Var.h2;
            if (k12Var3 == h72Var2) {
                a34 a34Var2 = h72Var2.F;
                return a34Var2 == null || a34Var2.getVisibility() != 0;
            }
        }
        return false;
    }

    @Override // hb
    public final void e(float f, float f2, boolean z) {
        f12 f12Var = this.x;
        s12 s12Var = f12Var.r0;
        s12Var.i4 = f;
        float f3 = s12Var.a4;
        if (f3 > 0.0f) {
            f = se4.A(f3, s12Var.b4, (s12Var.v2 != s12Var.q2 || z) ? 1.0f - f2 : f2, f);
            s12Var.i4 = f;
        }
        s12Var.U2.setTranslationY(f);
        s12Var.X2.setTranslationY(s12Var.i4);
        r7 r7Var = s12Var.b3;
        if (r7Var != null) {
            r7Var.setTranslationY(s12Var.i4);
        }
        r7 r7Var2 = s12Var.Z2;
        if (r7Var2 != null) {
            r7Var2.setTranslationY(s12Var.X2.getTranslationY());
        }
        ni5 ni5Var = s12Var.a3;
        if (ni5Var != null) {
            ni5Var.setTranslationY(s12Var.X2.getTranslationY());
        }
        s12Var.c3.setTranslationY(s12Var.i4);
        s12Var.L1(0);
        s12Var.F0 = s12Var.v2 != s12Var.q2 ? s12Var.i4 : 0.0f;
        s12Var.c.invalidate();
        f12Var.invalidate();
        s12Var.A2.invalidate();
        s12Var.F1();
        k12 k12Var = s12Var.v2;
        if (k12Var != null) {
            k12Var.n(s12Var.i4, f2);
        }
    }

    @Override // hb
    public final void f() {
        s12 s12Var = this.x.r0;
        s12Var.I1(s12Var.v2, 0);
        s12Var.Z3 = s12Var.Y3[0];
        s12Var.v2.y();
        if (!(s12Var.v2 instanceof o22) || s12Var.A3) {
            return;
        }
        int M = s12Var.d ? hl.M(84.0f) : 0;
        for (int i = 0; i < s12Var.u2.size(); i++) {
            ((o22) s12Var.u2.valueAt(i)).setMeasureOffsetY(M);
        }
    }

    @Override // hb
    public final void g(int i, boolean z) {
        int i2;
        f12 f12Var = this.x;
        s12 s12Var = f12Var.r0;
        int i3 = s12Var.Z3;
        if (i3 <= 0 || i3 == (i2 = s12Var.Y3[0]) || !(z || s12Var.v2 == s12Var.q2)) {
            s12Var.a4 = -1.0f;
        } else {
            s12Var.a4 = i3;
            s12Var.b4 = i2;
        }
        f12Var.invalidate();
        if ((s12Var.v2 instanceof o22) && !s12Var.A3) {
            p02 p02Var = s12Var.u3;
            if (z) {
                p02Var.setVisibility(8);
            } else {
                p02Var.setVisibility(0);
            }
        }
        s12Var.v2.z(i, z);
    }
}
