// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class dn0 implements sa4 {
    public final int a;
    public final sa4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ta4 h;

    public dn0(int i, sa4 sa4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = sa4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // sa4
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.A(this.a, f, -1.0f, null);
        }
    }

    @Override // sa4
    public final void J(float f, int i) {
        this.b.J(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        ta4 ta4Var = this.h;
        if (z2) {
            if (ta4Var == null) {
                ta4 ta4Var2 = new ta4(0, this, this.c, this.d, this.e);
                this.h = ta4Var2;
                ta4Var = ta4Var2;
            }
            ta4Var.a(f);
            return;
        }
        if (ta4Var != null) {
            ta4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            sa4 sa4Var = this.b;
            if (f2 != f) {
                this.e = f;
                sa4Var.A(i, f, -1.0f, null);
            }
            sa4Var.J(f, i);
        }
    }

    public dn0(int i, sa4 sa4Var, j63 j63Var, long j) {
        this(i, sa4Var, j63Var, j, false);
    }

    public dn0(long j, View view, Interpolator interpolator) {
        this(0, new cn0(view), interpolator, j, false);
    }
}
