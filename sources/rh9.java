// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public abstract class rh9 extends FrameLayout {
    public ml0 a;
    public final se1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public rh9(Context context) {
        super(context);
        se1 se1Var = new se1();
        se1Var.b = Long.MIN_VALUE;
        se1Var.a = -1;
        this.b = se1Var;
    }

    public final void c(ml0 ml0Var) {
        this.b.a(ml0Var, new y89((Object) this, (byte) 3));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = x0f.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        ml0 ml0Var = this.a;
        if (ml0Var == null || !ml0Var.n) {
            i2 = this.e;
        } else {
            i2 = ml0Var.l <= 0 ? 0 : hm.L(((r3 - 1) << 4) + 10);
        }
        ml0 ml0Var2 = this.a;
        if (ml0Var2 == null || !ml0Var2.o) {
            i3 = this.h;
        } else {
            if (ml0Var2.m > 0) {
                i3 = hm.L(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (nd6.a0) {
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
        if (nd6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
