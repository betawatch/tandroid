// default package

import android.graphics.Color;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l55 implements zm0 {
    public float a = 1.0f;
    public Object b;

    public l55(nn0 nn0Var) {
        this.b = nn0Var;
    }

    @Override // zm0
    public final int C1() {
        nn0 nn0Var = (nn0) this.b;
        int a = nn0Var.a(nn0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return lq2.o(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // zm0
    public final int G0() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.d);
    }

    @Override // zm0
    public final float J0() {
        return ((nn0) this.b).r;
    }

    @Override // zm0
    public final float K0() {
        return ((nn0) this.b).n;
    }

    @Override // zm0
    public final int O() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.c);
    }

    @Override // zm0
    public final int j() {
        nn0 nn0Var = (nn0) this.b;
        return nn0Var.a(nn0Var.e);
    }

    @Override // zm0
    public final float n1() {
        return 0.0f;
    }

    @Override // zm0
    public final int o1() {
        return 0;
    }

    @Override // zm0
    public final int z0() {
        return 0;
    }
}
