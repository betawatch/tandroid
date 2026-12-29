// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public abstract class to9 extends FrameLayout {
    public nm0 a;
    public final if1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public to9(Context context) {
        super(context);
        if1 if1Var = new if1();
        if1Var.b = Long.MIN_VALUE;
        if1Var.a = -1;
        this.b = if1Var;
    }

    public final void c(nm0 nm0Var) {
        this.b.a(nm0Var, new o79((Object) this, (byte) 8));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = zzh.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        nm0 nm0Var = this.a;
        if (nm0Var == null || !nm0Var.n) {
            i2 = this.e;
        } else {
            i2 = nm0Var.l <= 0 ? 0 : nm.M(((r3 - 1) << 4) + 10);
        }
        nm0 nm0Var2 = this.a;
        if (nm0Var2 == null || !nm0Var2.o) {
            i3 = this.h;
        } else {
            if (nm0Var2.m > 0) {
                i3 = nm.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (fj6.a0) {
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
        if (fj6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
