// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class bp0 implements zf4 {
    public final int a;
    public final zf4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ag4 h;

    public bp0(int i, zf4 zf4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = zf4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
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
        ag4 ag4Var = this.h;
        if (z2) {
            if (ag4Var == null) {
                ag4 ag4Var2 = new ag4(0, this, this.c, this.d, this.e);
                this.h = ag4Var2;
                ag4Var = ag4Var2;
            }
            ag4Var.a(f);
            return;
        }
        if (ag4Var != null) {
            ag4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            zf4 zf4Var = this.b;
            if (f2 != f) {
                this.e = f;
                zf4Var.P(i, f, -1.0f, null);
            }
            zf4Var.e0(f, i);
        }
    }

    @Override // zf4
    public final void e0(float f, int i) {
        this.b.e0(f, this.a);
    }

    public bp0(int i, zf4 zf4Var, c93 c93Var, long j) {
        this(i, zf4Var, c93Var, j, false);
    }

    public bp0(long j, View view, Interpolator interpolator) {
        this(0, new ap0(view), interpolator, j, false);
    }
}
