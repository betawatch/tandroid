// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fm0 implements d94 {
    public final int a;
    public final d94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public e94 h;

    public fm0(int i, d94 d94Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = d94Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (this.e != f) {
            this.e = f;
            this.b.B(this.a, f, -1.0f, null);
        }
    }

    @Override // d94
    public final void X(float f, int i) {
        this.b.X(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        e94 e94Var = this.h;
        if (z2) {
            if (e94Var == null) {
                e94 e94Var2 = new e94(0, this, this.c, this.d, this.e);
                this.h = e94Var2;
                e94Var = e94Var2;
            }
            e94Var.a(f);
            return;
        }
        if (e94Var != null) {
            e94Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            d94 d94Var = this.b;
            if (f2 != f) {
                this.e = f;
                d94Var.B(i, f, -1.0f, null);
            }
            d94Var.X(f, i);
        }
    }

    public fm0(int i, d94 d94Var, v43 v43Var, long j) {
        this(i, d94Var, v43Var, j, false);
    }

    public fm0(long j, View view, Interpolator interpolator) {
        this(0, new em0(view), interpolator, j, false);
    }
}
