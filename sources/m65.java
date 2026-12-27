// default package

import android.graphics.Color;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class m65 implements wn0 {
    public float a = 1.0f;
    public Object b;

    public m65(jo0 jo0Var) {
        this.b = jo0Var;
    }

    @Override // wn0
    public final int E1() {
        jo0 jo0Var = (jo0) this.b;
        int a = jo0Var.a(jo0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return gr2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // wn0
    public final int G0() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.d);
    }

    @Override // wn0
    public final float J0() {
        return ((jo0) this.b).r;
    }

    @Override // wn0
    public final float K0() {
        return ((jo0) this.b).n;
    }

    @Override // wn0
    public final int l() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.e);
    }

    @Override // wn0
    public final int m0() {
        jo0 jo0Var = (jo0) this.b;
        return jo0Var.a(jo0Var.c);
    }

    @Override // wn0
    public final float o1() {
        return 0.0f;
    }

    @Override // wn0
    public final int p1() {
        return 0;
    }

    @Override // wn0
    public final int z0() {
        return 0;
    }
}
