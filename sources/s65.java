// default package

import android.graphics.Color;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s65 implements ao0 {
    public float a = 1.0f;
    public Object b;

    public s65(no0 no0Var) {
        this.b = no0Var;
    }

    @Override // ao0
    public final int B1() {
        no0 no0Var = (no0) this.b;
        int a = no0Var.a(no0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return or2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // ao0
    public final int F0() {
        no0 no0Var = (no0) this.b;
        return no0Var.a(no0Var.d);
    }

    @Override // ao0
    public final float J0() {
        return ((no0) this.b).r;
    }

    @Override // ao0
    public final float K0() {
        return ((no0) this.b).n;
    }

    @Override // ao0
    public final int i() {
        no0 no0Var = (no0) this.b;
        return no0Var.a(no0Var.e);
    }

    @Override // ao0
    public final int k0() {
        no0 no0Var = (no0) this.b;
        return no0Var.a(no0Var.c);
    }

    @Override // ao0
    public final float l1() {
        return 0.0f;
    }

    @Override // ao0
    public final int m1() {
        return 0;
    }

    @Override // ao0
    public final int y0() {
        return 0;
    }
}
