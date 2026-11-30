// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public abstract class jh9 extends FrameLayout {
    public mk0 a;
    public final ud1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public jh9(Context context) {
        super(context);
        ud1 ud1Var = new ud1();
        ud1Var.b = Long.MIN_VALUE;
        ud1Var.a = -1;
        this.b = ud1Var;
    }

    public final void c(mk0 mk0Var) {
        this.b.a(mk0Var, new ud9(this, (byte) 1));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = l0f.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        mk0 mk0Var = this.a;
        if (mk0Var == null || !mk0Var.n) {
            i2 = this.e;
        } else {
            i2 = mk0Var.l <= 0 ? 0 : gl.M(((r3 - 1) << 4) + 10);
        }
        mk0 mk0Var2 = this.a;
        if (mk0Var2 == null || !mk0Var2.o) {
            i3 = this.h;
        } else {
            if (mk0Var2.m > 0) {
                i3 = gl.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (sc6.a0) {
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
        if (sc6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
