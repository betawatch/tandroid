// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class dn0 implements ta4 {
    public final int a;
    public final ta4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ua4 h;

    public dn0(int i, ta4 ta4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = ta4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.D(this.a, f, -1.0f, null);
        }
    }

    @Override // ta4
    public final void G(float f, int i) {
        this.b.G(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        ua4 ua4Var = this.h;
        if (z2) {
            if (ua4Var == null) {
                ua4 ua4Var2 = new ua4(0, this, this.c, this.d, this.e);
                this.h = ua4Var2;
                ua4Var = ua4Var2;
            }
            ua4Var.a(f);
            return;
        }
        if (ua4Var != null) {
            ua4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            ta4 ta4Var = this.b;
            if (f2 != f) {
                this.e = f;
                ta4Var.D(i, f, -1.0f, null);
            }
            ta4Var.G(f, i);
        }
    }

    public dn0(int i, ta4 ta4Var, k63 k63Var, long j) {
        this(i, ta4Var, k63Var, j, false);
    }

    public dn0(long j, View view, Interpolator interpolator) {
        this(0, new cn0(view), interpolator, j, false);
    }
}
