// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract class lf9 extends FrameLayout {
    public em0 a;
    public final ne1 b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int h;

    public lf9(Context context) {
        super(context);
        ne1 ne1Var = new ne1();
        ne1Var.b = Long.MIN_VALUE;
        ne1Var.a = -1;
        this.b = ne1Var;
    }

    public final void c(em0 em0Var) {
        this.b.a(em0Var, new jx8((Object) this, (byte) 10));
    }

    public int d() {
        return 0;
    }

    public void e(int i) {
        int i2;
        int d = e8i.d(this.a);
        int i3 = 0;
        int d2 = (i > 0 || d > 0) ? d() : 0;
        em0 em0Var = this.a;
        if (em0Var == null || !em0Var.n) {
            i2 = this.e;
        } else {
            i2 = em0Var.l <= 0 ? 0 : pm.M(((r3 - 1) << 4) + 10);
        }
        em0 em0Var2 = this.a;
        if (em0Var2 == null || !em0Var2.o) {
            i3 = this.h;
        } else {
            if (em0Var2.m > 0) {
                i3 = pm.M(((r4 - 1) << 4) + 10);
            }
        }
        int i4 = i + d2;
        int i5 = d + d2;
        int i6 = this.d;
        int i7 = this.f;
        if (md6.a0) {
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
        if (md6.a0) {
            setPadding(i, i2, i3 + i5, i4);
        } else {
            setPadding(i + i5, i2, i3, i4);
        }
    }
}
