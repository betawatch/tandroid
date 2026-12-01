// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public abstract class tj9 extends FrameLayout {
    public xk0 a;
    public final ge1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public tj9(Context context) {
        super(context);
        ge1 ge1Var = new ge1();
        ge1Var.b = Long.MIN_VALUE;
        ge1Var.a = -1;
        this.b = ge1Var;
    }

    public final void c(xk0 xk0Var) {
        this.b.a(xk0Var, new fg9(this, (byte) 1));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = m3f.d(this.a);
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
        if (ve6.a0) {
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
        if (ve6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
