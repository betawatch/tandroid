// default package

import android.graphics.Color;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class p65 implements zn0 {
    public float a;
    public final Object b;

    public p65(mo0 mo0Var) {
        this.a = 1.0f;
        this.b = mo0Var;
    }

    @Override // zn0
    public final int A1() {
        mo0 mo0Var = (mo0) this.b;
        int a = mo0Var.a(mo0Var.b);
        if (this.a >= 1.0f) {
            return a;
        }
        return mr2.p(a, Math.round(Math.max(0.0f, this.a) * Color.alpha(a)));
    }

    @Override // zn0
    public final int E0() {
        mo0 mo0Var = (mo0) this.b;
        return mo0Var.a(mo0Var.d);
    }

    @Override // zn0
    public final float I0() {
        return ((mo0) this.b).r;
    }

    @Override // zn0
    public final float J0() {
        return ((mo0) this.b).n;
    }

    @Override // zn0
    public final int i() {
        mo0 mo0Var = (mo0) this.b;
        return mo0Var.a(mo0Var.e);
    }

    @Override // zn0
    public final int j0() {
        mo0 mo0Var = (mo0) this.b;
        return mo0Var.a(mo0Var.c);
    }

    @Override // zn0
    public final float k1() {
        return 0.0f;
    }

    @Override // zn0
    public final int l1() {
        return 0;
    }

    @Override // zn0
    public final int x0() {
        return 0;
    }

    public p65(hw5 hw5Var, float f) {
        this.b = hw5Var;
        this.a = f;
    }
}
