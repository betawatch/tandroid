// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class on0 implements pb4 {
    public final int a;
    public final pb4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public qb4 h;

    public on0(int i, pb4 pb4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = pb4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // pb4
    public final void E(float f, int i) {
        this.b.E(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        qb4 qb4Var = this.h;
        if (z2) {
            if (qb4Var == null) {
                qb4 qb4Var2 = new qb4(0, this, this.c, this.d, this.e);
                this.h = qb4Var2;
                qb4Var = qb4Var2;
            }
            qb4Var.a(f);
            return;
        }
        if (qb4Var != null) {
            qb4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            pb4 pb4Var = this.b;
            if (f2 != f) {
                this.e = f;
                pb4Var.u(i, f, -1.0f, null);
            }
            pb4Var.E(f, i);
        }
    }

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.u(this.a, f, -1.0f, null);
        }
    }

    public on0(int i, pb4 pb4Var, f73 f73Var, long j) {
        this(i, pb4Var, f73Var, j, false);
    }

    public on0(long j, View view, Interpolator interpolator) {
        this(0, new nn0(view), interpolator, j, false);
    }
}
