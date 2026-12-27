// default package

import android.graphics.Color;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class l65 implements wn0 {
    public float a;
    public final Object b;

    public l65(jo0 jo0Var) {
        this.a = 1.0f;
        this.b = jo0Var;
    }

    @Override // wn0
    public final int D1() {
        jo0 jo0Var = (jo0) this.b;
        int a = jo0Var.a(jo0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return fr2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // wn0
    public final int F0() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.d);
    }

    @Override // wn0
    public final float I0() {
        return ((jo0) this.b).r;
    }

    @Override // wn0
    public final float J0() {
        return ((jo0) this.b).n;
    }

    @Override // wn0
    public final int l() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.e);
    }

    @Override // wn0
    public final int l0() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.c);
    }

    @Override // wn0
    public final float n1() {
        return 0.0f;
    }

    @Override // wn0
    public final int o1() {
        return 0;
    }

    @Override // wn0
    public final int y0() {
        return 0;
    }

    public l65(aw5 aw5Var, float f) {
        this.b = aw5Var;
        this.a = f;
    }
}
