// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public abstract class uu9 extends FrameLayout {
    public mm0 a;
    public final xf1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public uu9(Context context) {
        super(context);
        xf1 xf1Var = new xf1();
        xf1Var.b = Long.MIN_VALUE;
        xf1Var.a = -1;
        this.b = xf1Var;
    }

    public final void c(mm0 mm0Var) {
        this.b.a(mm0Var, new dp9((Object) this, (byte) 2));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = xjf.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        mm0 mm0Var = this.a;
        if (mm0Var == null || !mm0Var.n) {
            i2 = this.e;
        } else {
            i2 = mm0Var.l <= 0 ? 0 : cm.M(((r3 - 1) << 4) + 10);
        }
        mm0 mm0Var2 = this.a;
        if (mm0Var2 == null || !mm0Var2.o) {
            i3 = this.h;
        } else {
            if (mm0Var2.m > 0) {
                i3 = cm.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (on6.a0) {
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
        if (on6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
