// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class on0 implements qb4 {
    public final int a;
    public final qb4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public rb4 h;

    public on0(int i, qb4 qb4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = qb4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // qb4
    public final void E(float f, int i) {
        this.b.E(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        rb4 rb4Var = this.h;
        if (z2) {
            if (rb4Var == null) {
                rb4 rb4Var2 = new rb4(0, this, this.c, this.d, this.e);
                this.h = rb4Var2;
                rb4Var = rb4Var2;
            }
            rb4Var.a(f);
            return;
        }
        if (rb4Var != null) {
            rb4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            qb4 qb4Var = this.b;
            if (f2 != f) {
                this.e = f;
                qb4Var.u(i, f, -1.0f, null);
            }
            qb4Var.E(f, i);
        }
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.u(this.a, f, -1.0f, null);
        }
    }

    public on0(int i, qb4 qb4Var, f73 f73Var, long j) {
        this(i, qb4Var, f73Var, j, false);
    }

    public on0(long j, View view, Interpolator interpolator) {
        this(0, new nn0(view), interpolator, j, false);
    }
}
