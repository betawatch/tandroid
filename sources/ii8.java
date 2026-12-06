// default package

import android.content.Context;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ii8 extends af9 {
    public final float k;
    public final LinearInterpolator i = new LinearInterpolator();
    public final DecelerateInterpolator j = new DecelerateInterpolator(1.5f);
    public int l = 0;
    public int m = 0;

    public ii8(Context context) {
        this.k = 25.0f / context.getResources().getDisplayMetrics().densityDpi;
    }

    @Override // af9
    public final PointF a(int i) {
        pe9 pe9Var = this.c;
        if (pe9Var instanceof l96) {
            return ((l96) pe9Var).D0(i);
        }
        return null;
    }

    @Override // af9
    public final void d(int i, int i2, ze9 ze9Var) {
        if (this.b.y.r() == 0) {
            h();
            return;
        }
        int i3 = this.l;
        int i4 = i3 - i;
        if (i3 * i4 <= 0) {
            i4 = 0;
        }
        this.l = i4;
        int i5 = this.m;
        int i6 = i5 - i2;
        int i7 = i5 * i6 > 0 ? i6 : 0;
        this.m = i7;
        if (i4 == 0 && i7 == 0) {
            PointF a = a(this.a);
            if (a == null || (a.x == 0.0f && a.y == 0.0f)) {
                ze9Var.d = this.a;
                h();
            } else {
                af9.b(a);
                this.l = (int) (a.x * 10000.0f);
                this.m = (int) (a.y * 10000.0f);
                ze9Var.b((int) (this.l * 1.2f), (int) (this.m * 1.2f), (int) (((int) Math.ceil(10000.0f * this.k)) * 1.2f), this.i);
            }
        }
    }

    @Override // af9
    public final void f() {
        this.m = 0;
        this.l = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0038, code lost:
    
        if (r4 >= 0) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // af9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(View view, ze9 ze9Var) {
        int i;
        int ceil;
        pe9 pe9Var = this.c;
        if (pe9Var != null && pe9Var.d()) {
            qe9 qe9Var = (qe9) view.getLayoutParams();
            int w = pe9.w(view) - ((ViewGroup.MarginLayoutParams) qe9Var).leftMargin;
            int x = pe9.x(view) + ((ViewGroup.MarginLayoutParams) qe9Var).rightMargin;
            int C = pe9Var.C();
            int D = pe9Var.m - pe9Var.D();
            if (w <= C || x >= D) {
                int i2 = x - w;
                int i3 = (D - C) - i2;
                int i4 = i2 + i3;
                i = i3 - w;
                if (i <= 0) {
                    i = i4 - x;
                }
                ceil = (int) Math.ceil(((int) Math.ceil(Math.abs(i) * this.k)) / 0.3356d);
                if (Math.max(yt7.J2, ceil) <= 0) {
                    ze9Var.b(-i, 0, Math.max(400, ceil), this.j);
                    return;
                }
                return;
            }
        }
        i = 0;
        ceil = (int) Math.ceil(((int) Math.ceil(Math.abs(i) * this.k)) / 0.3356d);
        if (Math.max(yt7.J2, ceil) <= 0) {
        }
    }

    @Override // af9
    public final void e() {
    }
}
