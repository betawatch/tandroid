// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public abstract class bm9 extends FrameLayout {
    public ql0 a;
    public final xe1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public bm9(Context context) {
        super(context);
        xe1 xe1Var = new xe1();
        xe1Var.b = Long.MIN_VALUE;
        xe1Var.a = -1;
        this.b = xe1Var;
    }

    public final void c(ql0 ql0Var) {
        this.b.a(ql0Var, new am9(this, (byte) 0));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = l6f.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        ql0 ql0Var = this.a;
        if (ql0Var == null || !ql0Var.n) {
            i2 = this.e;
        } else {
            i2 = ql0Var.l <= 0 ? 0 : ul.M(((r3 - 1) << 4) + 10);
        }
        ql0 ql0Var2 = this.a;
        if (ql0Var2 == null || !ql0Var2.o) {
            i3 = this.h;
        } else {
            if (ql0Var2.m > 0) {
                i3 = ul.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (fg6.a0) {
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
        if (fg6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
