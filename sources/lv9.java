// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public abstract class lv9 extends FrameLayout {
    public mn0 a;
    public final ug1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public lv9(Context context) {
        super(context);
        ug1 ug1Var = new ug1();
        ug1Var.b = Long.MIN_VALUE;
        ug1Var.a = -1;
        this.b = ug1Var;
    }

    public final void c(mn0 mn0Var) {
        this.b.a(mn0Var, new zj9((Object) this, (byte) 4));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = clf.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        mn0 mn0Var = this.a;
        if (mn0Var == null || !mn0Var.n) {
            i2 = this.e;
        } else {
            i2 = mn0Var.l <= 0 ? 0 : cn.M(((r3 - 1) << 4) + 10);
        }
        mn0 mn0Var2 = this.a;
        if (mn0Var2 == null || !mn0Var2.o) {
            i3 = this.h;
        } else {
            if (mn0Var2.m > 0) {
                i3 = cn.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (uo6.a0) {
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
        if (uo6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
