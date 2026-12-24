// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public abstract class sp9 extends FrameLayout {
    public vl0 a;
    public final cf1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public sp9(Context context) {
        super(context);
        cf1 cf1Var = new cf1();
        cf1Var.b = Long.MIN_VALUE;
        cf1Var.a = -1;
        this.b = cf1Var;
    }

    public final void c(vl0 vl0Var) {
        this.b.a(vl0Var, new gh9((Object) this, (byte) 3));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = mcf.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        vl0 vl0Var = this.a;
        if (vl0Var == null || !vl0Var.n) {
            i2 = this.e;
        } else {
            i2 = vl0Var.l <= 0 ? 0 : bm.M(((r3 - 1) << 4) + 10);
        }
        vl0 vl0Var2 = this.a;
        if (vl0Var2 == null || !vl0Var2.o) {
            i3 = this.h;
        } else {
            if (vl0Var2.m > 0) {
                i3 = bm.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (wi6.a0) {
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
        if (wi6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
