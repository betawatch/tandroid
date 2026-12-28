// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public abstract class an9 extends FrameLayout {
    public nm0 a;
    public final hf1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public an9(Context context) {
        super(context);
        hf1 hf1Var = new hf1();
        hf1Var.b = Long.MIN_VALUE;
        hf1Var.a = -1;
        this.b = hf1Var;
    }

    public final void c(nm0 nm0Var) {
        this.b.a(nm0Var, new tb9((Object) this, (byte) 4));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = hwh.d(this.a);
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
        if (ki6.a0) {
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
        if (ki6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
