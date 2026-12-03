// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public abstract class jk9 extends FrameLayout {
    public jl0 a;
    public final se1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public jk9(Context context) {
        super(context);
        se1 se1Var = new se1();
        se1Var.b = Long.MIN_VALUE;
        se1Var.a = -1;
        this.b = se1Var;
    }

    public final void c(jl0 jl0Var) {
        this.b.a(jl0Var, new ik9(this, (byte) 0));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = k4f.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        jl0 jl0Var = this.a;
        if (jl0Var == null || !jl0Var.n) {
            i2 = this.e;
        } else {
            i2 = jl0Var.l <= 0 ? 0 : ol.M(((r3 - 1) << 4) + 10);
        }
        jl0 jl0Var2 = this.a;
        if (jl0Var2 == null || !jl0Var2.o) {
            i3 = this.h;
        } else {
            if (jl0Var2.m > 0) {
                i3 = ol.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (of6.a0) {
            setPadding(i6 + i5, i2, i7 + i4, i3);
        } else {
            setPadding(i6 + i4, i2, i7 + i5, i3);
        }
    }

    public final void f(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.h = i4;
        int i5 = this.c;
        if (of6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
