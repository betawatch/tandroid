// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fo0 implements df4 {
    public final int a;
    public final df4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ef4 h;

    public fo0(int i, df4 df4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = df4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // df4
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.L(this.a, f, -1.0f, null);
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        ef4 ef4Var = this.h;
        if (z2) {
            if (ef4Var == null) {
                ef4 ef4Var2 = new ef4(0, this, this.c, this.d, this.e);
                this.h = ef4Var2;
                ef4Var = ef4Var2;
            }
            ef4Var.a(f);
            return;
        }
        if (ef4Var != null) {
            ef4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            df4 df4Var = this.b;
            if (f2 != f) {
                this.e = f;
                df4Var.L(i, f, -1.0f, null);
            }
            df4Var.z0(f, i);
        }
    }

    @Override // df4
    public final void z0(float f, int i) {
        this.b.z0(f, this.a);
    }

    public fo0(int i, df4 df4Var, i83 i83Var, long j) {
        this(i, df4Var, i83Var, j, false);
    }

    public fo0(long j, View view, Interpolator interpolator) {
        this(0, new eo0(view), interpolator, j, false);
    }
}
