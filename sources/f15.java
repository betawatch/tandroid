// default package

import android.graphics.Color;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class f15 implements jm0 {
    public float a;
    public final Object b;

    public f15(xm0 xm0Var) {
        this.a = 1.0f;
        this.b = xm0Var;
    }

    @Override // jm0
    public final int A0() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.d);
    }

    @Override // jm0
    public final float J0() {
        return ((xm0) this.b).r;
    }

    @Override // jm0
    public final float K0() {
        return ((xm0) this.b).n;
    }

    @Override // jm0
    public final int K1() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.e);
    }

    @Override // jm0
    public final int M() {
        xm0 xm0Var = (xm0) this.b;
        return xm0Var.a(xm0Var.c);
    }

    @Override // jm0
    public final float c1() {
        return 0.0f;
    }

    @Override // jm0
    public final int g1() {
        return 0;
    }

    @Override // jm0
    public final int h1() {
        xm0 xm0Var = (xm0) this.b;
        int a = xm0Var.a(xm0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return hp2.o(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // jm0
    public final int j0() {
        return 0;
    }

    public f15(hq5 hq5Var, float f) {
        this.b = hq5Var;
        this.a = f;
    }
}
