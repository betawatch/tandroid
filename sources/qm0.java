// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class qm0 implements y94 {
    public final int a;
    public final y94 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public z94 h;

    public qm0(int i, y94 y94Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = y94Var;
        this.c = interpolator;
        this.d = j;
        this.f = z;
        this.e = z ? 1.0f : 0.0f;
    }

    @Override // y94
    public final void D(float f, int i) {
        this.b.D(f, this.a);
    }

    public final void a(boolean z, boolean z2) {
        if (this.f == z && z2) {
            return;
        }
        this.f = z;
        float f = z ? 1.0f : 0.0f;
        z94 z94Var = this.h;
        if (z2) {
            if (z94Var == null) {
                z94 z94Var2 = new z94(0, this, this.c, this.d, this.e);
                this.h = z94Var2;
                z94Var = z94Var2;
            }
            z94Var.a(f);
            return;
        }
        if (z94Var != null) {
            z94Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            y94 y94Var = this.b;
            if (f2 != f) {
                this.e = f;
                y94Var.v(i, f, -1.0f, null);
            }
            y94Var.D(f, i);
        }
    }

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (this.e != f) {
            this.e = f;
            this.b.v(this.a, f, -1.0f, null);
        }
    }

    public qm0(int i, y94 y94Var, q53 q53Var, long j) {
        this(i, y94Var, q53Var, j, false);
    }

    public qm0(long j, View view, Interpolator interpolator) {
        this(0, new pm0(view), interpolator, j, false);
    }
}
