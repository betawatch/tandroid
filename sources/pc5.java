// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class pc5 {
    public final bi9 a;
    public final oc5 b;
    public final rc5 c;
    public final qc5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public gi9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final nc5 v;
    public final ya5 w;

    public pc5(bi9 bi9Var, oc5 oc5Var, rc5 rc5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new nc5(this, (byte) 0);
        this.w = new ya5(this, (byte) 2);
        this.a = bi9Var;
        this.b = oc5Var;
        this.c = rc5Var;
        this.d = new qc5(bi9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.y(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
    
        if (r9 < r2.k) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(float f, float f2) {
        float f3;
        int top;
        int i;
        float n;
        bi9 bi9Var = this.a;
        bi9Var.I0();
        oc5 oc5Var = this.b;
        rc5 rc5Var = this.c;
        oc5Var.Q(rc5Var);
        if (rc5Var.l > 0) {
            int V = oc5Var.V();
            this.g = V;
            this.f = V;
            if (rc5Var.g(V) < 0) {
                return false;
            }
            int childCount = bi9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = bi9Var.getChildAt(i2);
                int d = oc5Var.d(childAt);
                if (d != Integer.MIN_VALUE) {
                    if (d == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (d == -2) {
                        top = childAt.getTop() + rc5Var.m;
                        break;
                    }
                    if (d >= 0) {
                        if (d < rc5Var.l) {
                            i = (rc5Var.k ? 1 : 0) + d;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (rc5Var.m(i3, d) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = rc5Var.n(i3) * (r7 / i3);
                                }
                                f3 = top2 - n;
                            }
                        }
                        i = -1;
                        if (i >= 0) {
                        }
                    } else {
                        if (d <= -3) {
                            i = (-3) - d;
                        }
                        i = -1;
                        if (i >= 0) {
                        }
                    }
                }
                i2++;
            }
            f3 = top;
            if (!Float.isNaN(f3)) {
                boolean i4 = oc5Var.i();
                float max = Math.max(oc5Var.T(), f3);
                float height = bi9Var.getHeight();
                rc5Var.o = i4;
                rc5Var.p = max;
                rc5Var.q = height;
                rc5Var.r = f;
                rc5Var.s = f2;
                rc5Var.t = this.f;
                rc5Var.u = f3;
                rc5Var.v = -1;
                rc5Var.o(rc5Var.d[r12]);
                this.i = rc5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                gi9 adapter = bi9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                oc5Var.J();
                oc5Var.I();
                bi9Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void c() {
        if (this.e != 0) {
            f();
            if (this.e == 3) {
                this.e = (byte) 0;
                this.h = false;
                m();
                int i = this.j;
                this.b.W(i, i != this.f);
            }
        }
    }

    public final void d() {
        rc5 rc5Var = this.c;
        int i = rc5Var.G > 0.0f ? rc5Var.w : rc5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        bi9 bi9Var = this.a;
        float height = bi9Var.getHeight();
        int[] iArr = this.m;
        if (rc5Var.h(height, iArr)) {
            int childCount = bi9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int d = this.b.d(bi9Var.getChildAt(i4));
                if (d >= 0) {
                    i2 = Math.min(i2, d);
                    i3 = Math.max(i3, d);
                }
            }
            if (i2 > iArr[0] || i3 < iArr[1]) {
                j();
            }
        }
    }

    public final void e() {
        int i = this.j;
        rc5 rc5Var = this.c;
        o(false, rc5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = rc5Var.c(0) == this.j ? 0 : 1;
        float a = rc5Var.a(i2);
        bi9 bi9Var = this.a;
        float height = bi9Var.getHeight();
        int[] iArr = this.m;
        if (rc5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            rc5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        bi9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            qc5 qc5Var = this.d;
            if (qc5Var.e == 2) {
                qc5Var.e = (byte) 3;
                qc5Var.g = -1;
                qc5Var.f = -1;
            }
            rc5 rc5Var = this.c;
            this.j = rc5Var.j(rc5Var.B);
            this.e = (byte) 2;
            b = 2;
        }
        if (b == 2) {
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                this.k = null;
                valueAnimator.cancel();
            }
            e();
        }
    }

    public final boolean g() {
        return this.e != 0;
    }

    public final void h() {
        if (this.r || this.e == 0) {
            return;
        }
        this.o = true;
        boolean z = this.p;
        bi9 bi9Var = this.a;
        if (!z) {
            this.p = true;
            bi9Var.postOnAnimation(this.w);
        }
        bi9Var.invalidate();
    }

    public final void i() {
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            this.b.W(i, i != this.f);
        }
    }

    public final void j() {
        this.h = true;
        float height = this.a.getHeight();
        rc5 rc5Var = this.c;
        int[] iArr = this.m;
        if (!rc5Var.h(height, iArr)) {
            a(rc5.i(rc5Var.a(0), rc5Var.a(1), rc5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = rc5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        rc5Var.l(i2, i, fArr);
        a(rc5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        rc5 rc5Var = this.c;
        int i = rc5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = rc5Var.G < 0.5f ? 0 : 1;
            int c = rc5Var.c(i3);
            int k = rc5Var.k(c, (Math.max(0, (int) Math.floor((rc5Var.s - rc5Var.a(i3)) / rc5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((rc5Var.r - rc5Var.H) / rc5Var.E)) - (i3 == 0 ? rc5Var.A : 0))));
            if (rc5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = rc5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < rc5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.n(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = rc5Var.c(i6);
            int m = rc5Var.v < 0 ? -1 : rc5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        rc5 rc5Var = this.c;
        float f = rc5Var.B;
        float f2 = rc5Var.d[i];
        float log = (float) Math.log(f);
        float log2 = (float) Math.log(f2);
        float abs = Math.abs(log2 - log);
        if (abs < 0.002f) {
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = ofFloat;
        ofFloat.setDuration((long) Math.min(280.0f, (abs * 300.0f) + 160.0f));
        this.k.setInterpolator(new DecelerateInterpolator(1.5f));
        this.k.addUpdateListener(new gz1(this, log, log2, (byte) 5));
        this.k.addListener(new xx4((Object) this, (byte) 4));
        this.k.start();
    }

    public final void m() {
        gi9 gi9Var = this.n;
        if (gi9Var != null) {
            gi9Var.a.unregisterObserver(this.v);
            this.n = null;
        }
        this.a.removeCallbacks(this.w);
        this.q = false;
        this.p = false;
        this.o = false;
        this.s = TLObject.FLAG_31;
        this.t = null;
    }

    public final void n() {
        if (!this.o || this.e == 0) {
            return;
        }
        this.o = false;
        rc5 rc5Var = this.c;
        boolean z = rc5Var.j;
        boolean z2 = rc5Var.k;
        int i = rc5Var.m;
        oc5 oc5Var = this.b;
        oc5Var.Q(rc5Var);
        if (rc5Var.l <= 0 || rc5Var.j != z || rc5Var.k != z2 || rc5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? oc5Var.P(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, rc5Var.l - 1);
            }
        }
        int i3 = rc5Var.v;
        if (i3 >= 0) {
            int i4 = rc5Var.w;
            if (!rc5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : rc5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (rc5Var.m(i4, i2) / i4) - iArr[1];
                    rc5Var.x -= rc5Var.n(i3) * i5;
                    rc5Var.y -= rc5Var.n(i4) * m2;
                    rc5Var.z -= i5 - m2;
                }
                float b = rc5Var.b(rc5Var.x, i3);
                float b2 = rc5Var.b(rc5Var.y, i4);
                if (b != rc5Var.x || b2 != rc5Var.y) {
                    rc5Var.x = b;
                    rc5Var.y = b2;
                    rc5Var.z = Math.round(((b - b2) * 2.0f) / (rc5Var.n(i4) + rc5Var.n(i3)));
                }
                rc5Var.u = rc5Var.t == i3 ? rc5Var.x : rc5Var.y;
            }
            rc5Var.o(rc5Var.B);
        }
        k();
    }

    public final void o(boolean z, float f) {
        n();
        this.c.o(f);
        k();
        if (z) {
            d();
        }
        this.a.invalidate();
        this.b.w();
    }

    public pc5(aua auaVar, oc5 oc5Var, int[] iArr) {
        this(auaVar, oc5Var, new rc5(iArr));
    }
}
