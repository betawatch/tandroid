// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class fn0 implements v94 {
    public final int a;
    public final v94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public w94 h;

    public fn0(int i, v94 v94Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = v94Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // v94
    public final void B(int i, float f, float f2, w94 w94Var) {
        if (this.e != f) {
            this.e = f;
            this.b.B(this.a, f, -1.0f, null);
        }
    }

    @Override // v94
    public final void X(float f, int i) {
        this.b.X(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        w94 w94Var = this.h;
        if (z2) {
            if (w94Var == null) {
                w94 w94Var2 = new w94(0, this, this.c, this.d, this.e);
                this.h = w94Var2;
                w94Var = w94Var2;
            }
            w94Var.a(f);
            return;
        }
        if (w94Var != null) {
            w94Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            v94 v94Var = this.b;
            if (f2 != f) {
                this.e = f;
                v94Var.B(i, f, -1.0f, null);
            }
            v94Var.X(f, i);
        }
    }

    public fn0(int i, v94 v94Var, r53 r53Var, long j) {
        this(i, v94Var, r53Var, j, false);
    }

    public fn0(long j, View view, Interpolator interpolator) {
        this(0, new en0(view), interpolator, j, false);
    }
}
