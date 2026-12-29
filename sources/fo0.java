// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class fo0 implements lc4 {
    public final int a;
    public final lc4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public mc4 h;

    public fo0(int i, lc4 lc4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = lc4Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.G(this.a, f, -1.0f, null);
        }
    }

    @Override // lc4
    public final void V(float f, int i) {
        this.b.V(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        mc4 mc4Var = this.h;
        if (z2) {
            if (mc4Var == null) {
                mc4 mc4Var2 = new mc4(0, this, this.c, this.d, this.e);
                this.h = mc4Var2;
                mc4Var = mc4Var2;
            }
            mc4Var.a(f);
            return;
        }
        if (mc4Var != null) {
            mc4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            lc4 lc4Var = this.b;
            if (f2 != f) {
                this.e = f;
                lc4Var.G(i, f, -1.0f, null);
            }
            lc4Var.V(f, i);
        }
    }

    public fo0(int i, lc4 lc4Var, i63 i63Var, long j) {
        this(i, lc4Var, i63Var, j, false);
    }

    public fo0(long j, View view, Interpolator interpolator) {
        this(0, new eo0(view), interpolator, j, false);
    }
}
