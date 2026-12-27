// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public abstract class fw9 extends FrameLayout {
    public jn0 a;
    public final qg1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public fw9(Context context) {
        super(context);
        qg1 qg1Var = new qg1();
        qg1Var.b = Long.MIN_VALUE;
        qg1Var.a = -1;
        this.b = qg1Var;
    }

    public final void c(jn0 jn0Var) {
        this.b.a(jn0Var, new ui9((Object) this, (byte) 6));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = r5h.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        jn0 jn0Var = this.a;
        if (jn0Var == null || !jn0Var.n) {
            i2 = this.e;
        } else {
            i2 = jn0Var.l <= 0 ? 0 : an.M(((r3 - 1) << 4) + 10);
        }
        jn0 jn0Var2 = this.a;
        if (jn0Var2 == null || !jn0Var2.o) {
            i3 = this.h;
        } else {
            if (jn0Var2.m > 0) {
                i3 = an.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (qo6.a0) {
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
        if (qo6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
