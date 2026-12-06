// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class in0 implements wa4 {
    public final int a;
    public final wa4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public xa4 h;

    public in0(int i, wa4 wa4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = wa4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // wa4
    public final void J(float f, int i) {
        this.b.J(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        xa4 xa4Var = this.h;
        if (z2) {
            if (xa4Var == null) {
                xa4 xa4Var2 = new xa4(0, this, this.c, this.d, this.e);
                this.h = xa4Var2;
                xa4Var = xa4Var2;
            }
            xa4Var.a(f);
            return;
        }
        if (xa4Var != null) {
            xa4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            wa4 wa4Var = this.b;
            if (f2 != f) {
                this.e = f;
                wa4Var.q(i, f, -1.0f, null);
            }
            wa4Var.J(f, i);
        }
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.q(this.a, f, -1.0f, null);
        }
    }

    public in0(int i, wa4 wa4Var, n63 n63Var, long j) {
        this(i, wa4Var, n63Var, j, false);
    }

    public in0(long j, View view, Interpolator interpolator) {
        this(0, new hn0(view), interpolator, j, false);
    }
}
