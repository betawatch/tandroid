// default package

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class m96 extends af9 {
    public static final boolean q;
    public PointF k;
    public final DisplayMetrics l;
    public float n;
    public final LinearInterpolator i = new LinearInterpolator();
    public final DecelerateInterpolator j = new DecelerateInterpolator();
    public boolean m = false;
    public int o = 0;
    public int p = 0;

    static {
        boolean z = j21.a;
        q = true;
    }

    public m96(Context context) {
        this.l = context.getResources().getDisplayMetrics();
    }

    @Override // af9
    public final void d(int i, int i2, ze9 ze9Var) {
        PointF pointF;
        if (this.b.y.r() == 0) {
            h();
            return;
        }
        if (q && (pointF = this.k) != null && (pointF.x * i < 0.0f || pointF.y * i2 < 0.0f)) {
            fpb.c("Scroll happened in the opposite direction of the target. Some calculations are wrong");
            return;
        }
        int i3 = this.o;
        int i4 = i3 - i;
        if (i3 * i4 <= 0) {
            i4 = 0;
        }
        this.o = i4;
        int i5 = this.p;
        int i6 = i5 - i2;
        int i7 = i5 * i6 > 0 ? i6 : 0;
        this.p = i7;
        if (i4 == 0 && i7 == 0) {
            q(ze9Var);
        }
    }

    @Override // af9
    public final void f() {
        this.p = 0;
        this.o = 0;
        this.k = null;
    }

    @Override // af9
    public void g(View view, ze9 ze9Var) {
        int j = j(o(), view);
        int k = k(p(), view);
        int m = m((int) Math.sqrt((k * k) + (j * j)));
        if (m > 0) {
            ze9Var.b(-j, -k, m, this.j);
        }
    }

    public int i(int i, int i2, int i3, int i4, int i5) {
        if (i5 == -1) {
            return i3 - i;
        }
        if (i5 != 0) {
            if (i5 == 1) {
                return i4 - i2;
            }
            eg6.i("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
            return 0;
        }
        int i6 = i3 - i;
        if (i6 > 0) {
            return i6;
        }
        int i7 = i4 - i2;
        if (i7 < 0) {
            return i7;
        }
        return 0;
    }

    public final int j(int i, View view) {
        pe9 pe9Var = this.c;
        if (pe9Var == null || !pe9Var.d()) {
            return 0;
        }
        qe9 qe9Var = (qe9) view.getLayoutParams();
        return i(pe9.w(view) - ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin, pe9.x(view) + ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin, pe9Var.C(), pe9Var.m - pe9Var.D(), i);
    }

    public int k(int i, View view) {
        pe9 pe9Var = this.c;
        if (pe9Var == null || !pe9Var.e()) {
            return 0;
        }
        qe9 qe9Var = (qe9) view.getLayoutParams();
        return i(pe9.y(view) - ((ViewGroup.MarginLayoutParams) qe9Var).topMargin, pe9.v(view) + ((ViewGroup.MarginLayoutParams) qe9Var).bottomMargin, pe9Var.E(), pe9Var.n - pe9Var.B(), i);
    }

    public float l(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int m(int i) {
        return (int) Math.ceil(n(i) / 0.3356d);
    }

    public int n(int i) {
        float abs = Math.abs(i);
        if (!this.m) {
            this.n = l(this.l);
            this.m = true;
        }
        return (int) Math.ceil(abs * this.n);
    }

    public final int o() {
        PointF pointF = this.k;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.x;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    public int p() {
        PointF pointF = this.k;
        if (pointF == null) {
            return 0;
        }
        float f = pointF.y;
        if (f != 0.0f) {
            return f > 0.0f ? 1 : -1;
        }
        return 0;
    }

    public void q(ze9 ze9Var) {
        PointF a = a(this.a);
        if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
            ze9Var.d = this.a;
            h();
            return;
        }
        af9.b(a);
        this.k = a;
        this.o = (int) (a.x * 10000.0f);
        this.p = (int) (a.y * 10000.0f);
        ze9Var.b((int) (this.o * 1.2f), (int) (this.p * 1.2f), (int) (n(10000) * 1.2f), this.i);
    }
}
