// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract class gj9 extends FrameLayout {
    public hm0 a;
    public final te1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public gj9(Context context) {
        super(context);
        te1 te1Var = new te1();
        te1Var.b = Long.MIN_VALUE;
        te1Var.a = -1;
        this.b = te1Var;
    }

    public final void c(hm0 hm0Var) {
        this.b.a(hm0Var, new s09((Object) this, (byte) 10));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = a8i.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        hm0 hm0Var = this.a;
        if (hm0Var == null || !hm0Var.n) {
            i2 = this.e;
        } else {
            i2 = hm0Var.l <= 0 ? 0 : pm.M(((r3 - 1) << 4) + 10);
        }
        hm0 hm0Var2 = this.a;
        if (hm0Var2 == null || !hm0Var2.o) {
            i3 = this.h;
        } else {
            if (hm0Var2.m > 0) {
                i3 = pm.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (rf6.a0) {
            setPadding(i6 + i5, i2, i7 + i4, i3);
        } else {
            setPadding(i6 + i4, i2, i7 + i5, i3);
        }
    }

    public final void g(int i, int i2, int i3, int i4) {
        this.d = i;
        this.e = i2;
        this.f = i3;
        this.h = i4;
        int i5 = this.c;
        if (rf6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
