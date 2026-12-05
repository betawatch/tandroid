// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public abstract class ql9 extends FrameLayout {
    public kl0 a;
    public final te1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public ql9(Context context) {
        super(context);
        te1 te1Var = new te1();
        te1Var.b = Long.MIN_VALUE;
        te1Var.a = -1;
        this.b = te1Var;
    }

    public final void c(kl0 kl0Var) {
        this.b.a(kl0Var, new pl9(this, (byte) 0));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = h6f.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        kl0 kl0Var = this.a;
        if (kl0Var == null || !kl0Var.n) {
            i2 = this.e;
        } else {
            i2 = kl0Var.l <= 0 ? 0 : pl.M(((r3 - 1) << 4) + 10);
        }
        kl0 kl0Var2 = this.a;
        if (kl0Var2 == null || !kl0Var2.o) {
            i3 = this.h;
        } else {
            if (kl0Var2.m > 0) {
                i3 = pl.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (ag6.a0) {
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
        if (ag6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
