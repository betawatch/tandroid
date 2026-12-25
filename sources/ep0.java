// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ep0 implements fg4 {
    public final int a;
    public final fg4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public gg4 h;

    public ep0(int i, fg4 fg4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = fg4Var;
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
        gg4 gg4Var = this.h;
        if (z2) {
            if (gg4Var == null) {
                gg4 gg4Var2 = new gg4(0, this, this.c, this.d, this.e);
                this.h = gg4Var2;
                gg4Var = gg4Var2;
            }
            gg4Var.a(f);
            return;
        }
        if (gg4Var != null) {
            gg4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            fg4 fg4Var = this.b;
            if (f2 != f) {
                this.e = f;
                fg4Var.w(i, f, -1.0f, null);
            }
            fg4Var.u0(f, i);
        }
    }

    @Override // fg4
    public final void u0(float f, int i) {
        this.b.u0(f, this.a);
    }

    @Override // fg4
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.w(this.a, f, -1.0f, null);
        }
    }

    public ep0(int i, fg4 fg4Var, k93 k93Var, long j) {
        this(i, fg4Var, k93Var, j, false);
    }

    public ep0(long j, View view, Interpolator interpolator) {
        this(0, new dp0(view), interpolator, j, false);
    }
}
