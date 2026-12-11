// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class on0 implements za4 {
    public final int a;
    public final za4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ab4 h;

    public on0(int i, za4 za4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = za4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // za4
    public final void I(float f, int i) {
        this.b.I(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        ab4 ab4Var = this.h;
        if (z2) {
            if (ab4Var == null) {
                ab4 ab4Var2 = new ab4(0, this, this.c, this.d, this.e);
                this.h = ab4Var2;
                ab4Var = ab4Var2;
            }
            ab4Var.a(f);
            return;
        }
        if (ab4Var != null) {
            ab4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            za4 za4Var = this.b;
            if (f2 != f) {
                this.e = f;
                za4Var.q(i, f, -1.0f, null);
            }
            za4Var.I(f, i);
        }
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.q(this.a, f, -1.0f, null);
        }
    }

    public on0(int i, za4 za4Var, r63 r63Var, long j) {
        this(i, za4Var, r63Var, j, false);
    }

    public on0(long j, View view, Interpolator interpolator) {
        this(0, new nn0(view), interpolator, j, false);
    }
}
