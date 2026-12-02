// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public abstract class uj9 extends FrameLayout {
    public xk0 a;
    public final ge1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public uj9(Context context) {
        super(context);
        ge1 ge1Var = new ge1();
        ge1Var.b = Long.MIN_VALUE;
        ge1Var.a = -1;
        this.b = ge1Var;
    }

    public final void c(xk0 xk0Var) {
        this.b.a(xk0Var, new tj9(this, (byte) 0));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = n3f.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        xk0 xk0Var = this.a;
        if (xk0Var == null || !xk0Var.n) {
            i2 = this.e;
        } else {
            i2 = xk0Var.l <= 0 ? 0 : gl.M(((r3 - 1) << 4) + 10);
        }
        xk0 xk0Var2 = this.a;
        if (xk0Var2 == null || !xk0Var2.o) {
            i3 = this.h;
        } else {
            if (xk0Var2.m > 0) {
                i3 = gl.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (ue6.a0) {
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
        if (ue6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
