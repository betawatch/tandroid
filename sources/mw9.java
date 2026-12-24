// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public abstract class mw9 extends FrameLayout {
    public nn0 a;
    public final wg1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public mw9(Context context) {
        super(context);
        wg1 wg1Var = new wg1();
        wg1Var.b = Long.MIN_VALUE;
        wg1Var.a = -1;
        this.b = wg1Var;
    }

    public final void c(nn0 nn0Var) {
        this.b.a(nn0Var, new jk9((Object) this, (byte) 5));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = kmf.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        nn0 nn0Var = this.a;
        if (nn0Var == null || !nn0Var.n) {
            i2 = this.e;
        } else {
            i2 = nn0Var.l <= 0 ? 0 : cn.M(((r3 - 1) << 4) + 10);
        }
        nn0 nn0Var2 = this.a;
        if (nn0Var2 == null || !nn0Var2.o) {
            i3 = this.h;
        } else {
            if (nn0Var2.m > 0) {
                i3 = cn.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (xo6.a0) {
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
        if (xo6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
