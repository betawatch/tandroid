// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bp0 implements ag4 {
    public final int a;
    public final ag4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public bg4 h;

    public bp0(int i, ag4 ag4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = ag4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // ag4
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.P(this.a, f, -1.0f, null);
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        bg4 bg4Var = this.h;
        if (z2) {
            if (bg4Var == null) {
                bg4 bg4Var2 = new bg4(0, this, this.c, this.d, this.e);
                this.h = bg4Var2;
                bg4Var = bg4Var2;
            }
            bg4Var.a(f);
            return;
        }
        if (bg4Var != null) {
            bg4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            ag4 ag4Var = this.b;
            if (f2 != f) {
                this.e = f;
                ag4Var.P(i, f, -1.0f, null);
            }
            ag4Var.e0(f, i);
        }
    }

    @Override // ag4
    public final void e0(float f, int i) {
        this.b.e0(f, this.a);
    }

    public bp0(int i, ag4 ag4Var, d93 d93Var, long j) {
        this(i, ag4Var, d93Var, j, false);
    }

    public bp0(long j, View view, Interpolator interpolator) {
        this(0, new ap0(view), interpolator, j, false);
    }
}
