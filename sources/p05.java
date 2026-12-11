// default package

import android.graphics.Color;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p05 implements jm0 {
    public float a;
    public final Object b;

    public p05(xm0 xm0Var) {
        this.a = 1.0f;
        this.b = xm0Var;
    }

    @Override // jm0
    public final int F0() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.d);
    }

    @Override // jm0
    public final int F1() {
        xm0 xm0Var = (xm0) this.b;
        int a = xm0Var.a(xm0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return vo2.o(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // jm0
    public final float H0() {
        return ((xm0) this.b).r;
    }

    @Override // jm0
    public final float J0() {
        return ((xm0) this.b).n;
    }

    @Override // jm0
    public final int U() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.c);
    }

    @Override // jm0
    public final int b2() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.e);
    }

    @Override // jm0
    public final float r1() {
        return 0.0f;
    }

    @Override // jm0
    public final int s1() {
        return 0;
    }

    @Override // jm0
    public final int t0() {
        return 0;
    }

    public p05(mp5 mp5Var, float f) {
        this.b = mp5Var;
        this.a = f;
    }
}
