// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class e12 extends gb {
    public final /* synthetic */ f12 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e12(f12 f12Var, f12 f12Var2) {
        super(f12Var2);
        this.x = f12Var;
    }

    @Override // gb
    public final boolean b() {
        x24 x24Var;
        s12 s12Var = this.x.l0;
        if ((!s12Var.J || s12Var.r2) && s12Var.p3) {
            k12 k12Var = s12Var.v2;
            if (k12Var != s12Var.g2 && k12Var != s12Var.h2 && !s12Var.V0().m()) {
                return true;
            }
            k12 k12Var2 = s12Var.v2;
            g72 g72Var = s12Var.g2;
            if (k12Var2 == g72Var && ((x24Var = g72Var.F) == null || x24Var.getVisibility() != 0)) {
                return true;
            }
            k12 k12Var3 = s12Var.v2;
            g72 g72Var2 = s12Var.h2;
            if (k12Var3 == g72Var2) {
                x24 x24Var2 = g72Var2.F;
                return x24Var2 == null || x24Var2.getVisibility() != 0;
            }
        }
        return false;
    }

    @Override // gb
    public final void e(float f, float f2, boolean z) {
        f12 f12Var = this.x;
        s12 s12Var = f12Var.l0;
        s12Var.i4 = f;
        float f3 = s12Var.a4;
        if (f3 > 0.0f) {
            f = me4.A(f3, s12Var.b4, (s12Var.v2 != s12Var.q2 || z) ? 1.0f - f2 : f2, f);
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
        jh5 jh5Var = s12Var.a3;
        if (jh5Var != null) {
            jh5Var.setTranslationY(s12Var.X2.getTranslationY());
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

    @Override // gb
    public final void f() {
        s12 s12Var = this.x.l0;
        s12Var.I1(s12Var.v2, 0);
        s12Var.Z3 = s12Var.Y3[0];
        s12Var.v2.z();
        if (!(s12Var.v2 instanceof o22) || s12Var.A3) {
            return;
        }
        int M = s12Var.d ? gl.M(84.0f) : 0;
        for (int i = 0; i < s12Var.u2.size(); i++) {
            ((o22) s12Var.u2.valueAt(i)).setMeasureOffsetY(M);
        }
    }

    @Override // gb
    public final void g(int i, boolean z) {
        int i2;
        f12 f12Var = this.x;
        s12 s12Var = f12Var.l0;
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
        s12Var.v2.A(i, z);
    }
}
