// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class fm0 implements b94 {
    public final int a;
    public final b94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public c94 h;

    public fm0(int i, b94 b94Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = b94Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        c94 c94Var = this.h;
        if (z2) {
            if (c94Var == null) {
                c94 c94Var2 = new c94(0, this, this.c, this.d, this.e);
                this.h = c94Var2;
                c94Var = c94Var2;
            }
            c94Var.a(f);
            return;
        }
        if (c94Var != null) {
            c94Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            b94 b94Var = this.b;
            if (f2 != f) {
                this.e = f;
                b94Var.t(i, f, -1.0f, null);
            }
            b94Var.v0(f, i);
        }
    }

    @Override // b94
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (this.e != f) {
            this.e = f;
            this.b.t(this.a, f, -1.0f, null);
        }
    }

    @Override // b94
    public final void v0(float f, int i) {
        this.b.v0(f, this.a);
    }

    public fm0(int i, b94 b94Var, t43 t43Var, long j) {
        this(i, b94Var, t43Var, j, false);
    }

    public fm0(long j, View view, Interpolator interpolator) {
        this(0, new em0(view), interpolator, j, false);
    }
}
