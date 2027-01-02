// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class f95 {
    public final a89 a;
    public final e95 b;
    public final h95 c;
    public final g95 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public d89 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final d95 v;
    public final c55 w;

    public f95(a89 a89Var, e95 e95Var, h95 h95Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new d95(this, (byte) 0);
        this.w = new c55(this, (byte) 6);
        this.a = a89Var;
        this.b = e95Var;
        this.c = h95Var;
        this.d = new g95(a89Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.I(f, f2, i, i2);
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
        a89 a89Var = this.a;
        a89Var.I0();
        e95 e95Var = this.b;
        h95 h95Var = this.c;
        e95Var.i0(h95Var);
        if (h95Var.l > 0) {
            int t0 = e95Var.t0();
            this.g = t0;
            this.f = t0;
            if (h95Var.g(t0) < 0) {
                return false;
            }
            int childCount = a89Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = a89Var.getChildAt(i2);
                int c = e95Var.c(childAt);
                if (c != Integer.MIN_VALUE) {
                    if (c == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (c == -2) {
                        top = childAt.getTop() + h95Var.m;
                        break;
                    }
                    if (c >= 0) {
                        if (c < h95Var.l) {
                            i = (h95Var.k ? 1 : 0) + c;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (h95Var.m(i3, c) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = h95Var.n(i3) * (r7 / i3);
                                }
                                f3 = top2 - n;
                            }
                        }
                        i = -1;
                        if (i >= 0) {
                        }
                    } else {
                        if (c <= -3) {
                            i = (-3) - c;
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
                boolean g = e95Var.g();
                float max = Math.max(e95Var.n0(), f3);
                float height = a89Var.getHeight();
                h95Var.o = g;
                h95Var.p = max;
                h95Var.q = height;
                h95Var.r = f;
                h95Var.s = f2;
                h95Var.t = this.f;
                h95Var.u = f3;
                h95Var.v = -1;
                h95Var.o(h95Var.d[r12]);
                this.i = h95Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                d89 adapter = a89Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                e95Var.b0();
                e95Var.Y();
                a89Var.invalidate();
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
                this.b.u0(i, i != this.f);
            }
        }
    }

    public final void d() {
        h95 h95Var = this.c;
        int i = h95Var.G > 0.0f ? h95Var.w : h95Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        a89 a89Var = this.a;
        float height = a89Var.getHeight();
        int[] iArr = this.m;
        if (h95Var.h(height, iArr)) {
            int childCount = a89Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int c = this.b.c(a89Var.getChildAt(i4));
                if (c >= 0) {
                    i2 = Math.min(i2, c);
                    i3 = Math.max(i3, c);
                }
            }
            if (i2 > iArr[0] || i3 < iArr[1]) {
                j();
            }
        }
    }

    public final void e() {
        int i = this.j;
        h95 h95Var = this.c;
        o(false, h95Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = h95Var.c(0) == this.j ? 0 : 1;
        float a = h95Var.a(i2);
        a89 a89Var = this.a;
        float height = a89Var.getHeight();
        int[] iArr = this.m;
        if (h95Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            h95Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        a89Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            g95 g95Var = this.d;
            if (g95Var.e == 2) {
                g95Var.e = (byte) 3;
                g95Var.g = -1;
                g95Var.f = -1;
            }
            h95 h95Var = this.c;
            this.j = h95Var.j(h95Var.B);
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
        a89 a89Var = this.a;
        if (!z) {
            this.p = true;
            a89Var.postOnAnimation(this.w);
        }
        a89Var.invalidate();
    }

    public final void i() {
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            this.b.u0(i, i != this.f);
        }
    }

    public final void j() {
        this.h = true;
        float height = this.a.getHeight();
        h95 h95Var = this.c;
        int[] iArr = this.m;
        if (!h95Var.h(height, iArr)) {
            a(h95.i(h95Var.a(0), h95Var.a(1), h95Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = h95Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        h95Var.l(i2, i, fArr);
        a(h95Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        h95 h95Var = this.c;
        int i = h95Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = h95Var.G < 0.5f ? 0 : 1;
            int c = h95Var.c(i3);
            int k = h95Var.k(c, (Math.max(0, (int) Math.floor((h95Var.s - h95Var.a(i3)) / h95Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((h95Var.r - h95Var.H) / h95Var.E)) - (i3 == 0 ? h95Var.A : 0))));
            if (h95Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = h95Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < h95Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.t(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = h95Var.c(i6);
            int m = h95Var.v < 0 ? -1 : h95Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        h95 h95Var = this.c;
        float f = h95Var.B;
        float f2 = h95Var.d[i];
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
        this.k.addUpdateListener(new ux1(this, log, log2, (byte) 5));
        this.k.addListener(new xe4((Object) this, (byte) 8));
        this.k.start();
    }

    public final void m() {
        d89 d89Var = this.n;
        if (d89Var != null) {
            d89Var.a.unregisterObserver(this.v);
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
        h95 h95Var = this.c;
        boolean z = h95Var.j;
        boolean z2 = h95Var.k;
        int i = h95Var.m;
        e95 e95Var = this.b;
        e95Var.i0(h95Var);
        if (h95Var.l <= 0 || h95Var.j != z || h95Var.k != z2 || h95Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? e95Var.c0(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, h95Var.l - 1);
            }
        }
        int i3 = h95Var.v;
        if (i3 >= 0) {
            int i4 = h95Var.w;
            if (!h95Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : h95Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (h95Var.m(i4, i2) / i4) - iArr[1];
                    h95Var.x -= h95Var.n(i3) * i5;
                    h95Var.y -= h95Var.n(i4) * m2;
                    h95Var.z -= i5 - m2;
                }
                float b = h95Var.b(h95Var.x, i3);
                float b2 = h95Var.b(h95Var.y, i4);
                if (b != h95Var.x || b2 != h95Var.y) {
                    h95Var.x = b;
                    h95Var.y = b2;
                    h95Var.z = Math.round(((b - b2) * 2.0f) / (h95Var.n(i4) + h95Var.n(i3)));
                }
                h95Var.u = h95Var.t == i3 ? h95Var.x : h95Var.y;
            }
            h95Var.o(h95Var.B);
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
        this.b.B();
    }

    public f95(qga qgaVar, e95 e95Var, int[] iArr) {
        this(qgaVar, e95Var, new h95(iArr));
    }
}
