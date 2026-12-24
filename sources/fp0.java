// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class fp0 implements hg4 {
    public final int a;
    public final hg4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ig4 h;

    public fp0(int i, hg4 hg4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = hg4Var;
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
        ig4 ig4Var = this.h;
        if (z2) {
            if (ig4Var == null) {
                ig4 ig4Var2 = new ig4(0, this, this.c, this.d, this.e);
                this.h = ig4Var2;
                ig4Var = ig4Var2;
            }
            ig4Var.a(f);
            return;
        }
        if (ig4Var != null) {
            ig4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            hg4 hg4Var = this.b;
            if (f2 != f) {
                this.e = f;
                hg4Var.w(i, f, -1.0f, null);
            }
            hg4Var.v0(f, i);
        }
    }

    @Override // hg4
    public final void v0(float f, int i) {
        this.b.v0(f, this.a);
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.w(this.a, f, -1.0f, null);
        }
    }

    public fp0(int i, hg4 hg4Var, m93 m93Var, long j) {
        this(i, hg4Var, m93Var, j, false);
    }

    public fp0(long j, View view, Interpolator interpolator) {
        this(0, new ep0(view), interpolator, j, false);
    }
}
