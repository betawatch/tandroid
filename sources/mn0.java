// default package

import android.view.View;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mn0 implements nb4 {
    public final int a;
    public final nb4 b;
    public Interpolator c;
    public long d;
    public float e;
    public boolean f;
    public ob4 h;

    public mn0(int i, nb4 nb4Var, Interpolator interpolator, long j, boolean z) {
        this.a = i;
        this.b = nb4Var;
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
        ob4 ob4Var = this.h;
        if (z2) {
            if (ob4Var == null) {
                ob4 ob4Var2 = new ob4(0, this, this.c, this.d, this.e);
                this.h = ob4Var2;
                ob4Var = ob4Var2;
            }
            ob4Var.a(f);
            return;
        }
        if (ob4Var != null) {
            ob4Var.c(f);
        }
        float f2 = this.e;
        if (f2 != f) {
            int i = this.a;
            nb4 nb4Var = this.b;
            if (f2 != f) {
                this.e = f;
                nb4Var.y(i, f, -1.0f, null);
            }
            nb4Var.o0(f, i);
        }
    }

    @Override // nb4
    public final void o0(float f, int i) {
        this.b.o0(f, this.a);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (this.e != f) {
            this.e = f;
            this.b.y(this.a, f, -1.0f, null);
        }
    }

    public mn0(int i, nb4 nb4Var, a73 a73Var, long j) {
        this(i, nb4Var, a73Var, j, false);
    }

    public mn0(long j, View view, Interpolator interpolator) {
        this(0, new ln0(view), interpolator, j, false);
    }
}
