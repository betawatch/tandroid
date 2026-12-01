// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qm0 implements z94 {
    public final int a;
    public final z94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public aa4 h;

    public qm0(int i, z94 z94Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = z94Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // z94
    public final void D(float f, int i) {
        this.b.D(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        aa4 aa4Var = this.h;
        if (z2) {
            if (aa4Var == null) {
                aa4 aa4Var2 = new aa4(0, this, this.c, this.d, this.e);
                this.h = aa4Var2;
                aa4Var = aa4Var2;
            }
            aa4Var.a(f);
            return;
        }
        if (aa4Var != null) {
            aa4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            z94 z94Var = this.b;
            if (f2 != f) {
                this.e = f;
                z94Var.v(i, f, -1.0f, null);
            }
            z94Var.D(f, i);
        }
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.v(this.a, f, -1.0f, null);
        }
    }

    public qm0(int i, z94 z94Var, q53 q53Var, long j) {
        this(i, z94Var, q53Var, j, false);
    }

    public qm0(long j, View view, Interpolator interpolator) {
        this(0, new pm0(view), interpolator, j, false);
    }
}
