// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nn0 implements ab4 {
    public final int a;
    public final ab4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public bb4 h;

    public nn0(int i, ab4 ab4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = ab4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // ab4
    public final void D(float f, int i) {
        this.b.D(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        bb4 bb4Var = this.h;
        if (z2) {
            if (bb4Var == null) {
                bb4 bb4Var2 = new bb4(0, this, this.c, this.d, this.e);
                this.h = bb4Var2;
                bb4Var = bb4Var2;
            }
            bb4Var.a(f);
            return;
        }
        if (bb4Var != null) {
            bb4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            ab4 ab4Var = this.b;
            if (f2 != f) {
                this.e = f;
                ab4Var.t(i, f, -1.0f, null);
            }
            ab4Var.D(f, i);
        }
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.t(this.a, f, -1.0f, null);
        }
    }

    public nn0(int i, ab4 ab4Var, t63 t63Var, long j) {
        this(i, ab4Var, t63Var, j, false);
    }

    public nn0(long j, View view, Interpolator interpolator) {
        this(0, new mn0(view), interpolator, j, false);
    }
}
