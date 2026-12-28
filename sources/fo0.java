// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class fo0 implements kc4 {
    public final int a;
    public final kc4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public lc4 h;

    public fo0(int i, kc4 kc4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = kc4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // kc4
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.G(this.a, f, -1.0f, null);
        }
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        lc4 lc4Var = this.h;
        if (z2) {
            if (lc4Var == null) {
                lc4 lc4Var2 = new lc4(0, this, this.c, this.d, this.e);
                this.h = lc4Var2;
                lc4Var = lc4Var2;
            }
            lc4Var.a(f);
            return;
        }
        if (lc4Var != null) {
            lc4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            kc4 kc4Var = this.b;
            if (f2 != f) {
                this.e = f;
                kc4Var.G(i, f, -1.0f, null);
            }
            kc4Var.a0(f, i);
        }
    }

    @Override // kc4
    public final void a0(float f, int i) {
        this.b.a0(f, this.a);
    }

    public fo0(int i, kc4 kc4Var, h63 h63Var, long j) {
        this(i, kc4Var, h63Var, j, false);
    }

    public fo0(long j, View view, Interpolator interpolator) {
        this(0, new eo0(view), interpolator, j, false);
    }
}
