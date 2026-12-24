// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class gi5 {
    public final uo9 a;
    public final fi5 b;
    public final ii5 c;
    public final hi5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public zo9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final ei5 v;
    public final rb5 w;

    public gi5(uo9 uo9Var, fi5 fi5Var, ii5 ii5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new ei5(this, (byte) 0);
        this.w = new rb5(this, (byte) 8);
        this.a = uo9Var;
        this.b = fi5Var;
        this.c = ii5Var;
        this.d = new hi5(uo9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.v(f, f2, i, i2);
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
        uo9 uo9Var = this.a;
        uo9Var.I0();
        fi5 fi5Var = this.b;
        ii5 ii5Var = this.c;
        fi5Var.K(ii5Var);
        if (ii5Var.l > 0) {
            int S = fi5Var.S();
            this.g = S;
            this.f = S;
            if (ii5Var.g(S) < 0) {
                return false;
            }
            int childCount = uo9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = uo9Var.getChildAt(i2);
                int c = fi5Var.c(childAt);
                if (c != Integer.MIN_VALUE) {
                    if (c == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (c == -2) {
                        top = childAt.getTop() + ii5Var.m;
                        break;
                    }
                    if (c >= 0) {
                        if (c < ii5Var.l) {
                            i = (ii5Var.k ? 1 : 0) + c;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (ii5Var.m(i3, c) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = ii5Var.n(i3) * (r7 / i3);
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
                boolean g = fi5Var.g();
                float max = Math.max(fi5Var.M(), f3);
                float height = uo9Var.getHeight();
                ii5Var.o = g;
                ii5Var.p = max;
                ii5Var.q = height;
                ii5Var.r = f;
                ii5Var.s = f2;
                ii5Var.t = this.f;
                ii5Var.u = f3;
                ii5Var.v = -1;
                ii5Var.o(ii5Var.d[r12]);
                this.i = ii5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                zo9 adapter = uo9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                fi5Var.F();
                fi5Var.E();
                uo9Var.invalidate();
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
                this.b.T(i, i != this.f);
            }
        }
    }

    public final void d() {
        ii5 ii5Var = this.c;
        int i = ii5Var.G > 0.0f ? ii5Var.w : ii5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        uo9 uo9Var = this.a;
        float height = uo9Var.getHeight();
        int[] iArr = this.m;
        if (ii5Var.h(height, iArr)) {
            int childCount = uo9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int c = this.b.c(uo9Var.getChildAt(i4));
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
        ii5 ii5Var = this.c;
        o(false, ii5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = ii5Var.c(0) == this.j ? 0 : 1;
        float a = ii5Var.a(i2);
        uo9 uo9Var = this.a;
        float height = uo9Var.getHeight();
        int[] iArr = this.m;
        if (ii5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            ii5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        uo9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            hi5 hi5Var = this.d;
            if (hi5Var.e == 2) {
                hi5Var.e = (byte) 3;
                hi5Var.g = -1;
                hi5Var.f = -1;
            }
            ii5 ii5Var = this.c;
            this.j = ii5Var.j(ii5Var.B);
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
        uo9 uo9Var = this.a;
        if (!z) {
            this.p = true;
            uo9Var.postOnAnimation(this.w);
        }
        uo9Var.invalidate();
    }

    public final void i() {
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            this.b.T(i, i != this.f);
        }
    }

    public final void j() {
        this.h = true;
        float height = this.a.getHeight();
        ii5 ii5Var = this.c;
        int[] iArr = this.m;
        if (!ii5Var.h(height, iArr)) {
            a(ii5.i(ii5Var.a(0), ii5Var.a(1), ii5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = ii5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        ii5Var.l(i2, i, fArr);
        a(ii5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        ii5 ii5Var = this.c;
        int i = ii5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = ii5Var.G < 0.5f ? 0 : 1;
            int c = ii5Var.c(i3);
            int k = ii5Var.k(c, (Math.max(0, (int) Math.floor((ii5Var.s - ii5Var.a(i3)) / ii5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((ii5Var.r - ii5Var.H) / ii5Var.E)) - (i3 == 0 ? ii5Var.A : 0))));
            if (ii5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = ii5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < ii5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.o(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = ii5Var.c(i6);
            int m = ii5Var.v < 0 ? -1 : ii5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        ii5 ii5Var = this.c;
        float f = ii5Var.B;
        float f2 = ii5Var.d[i];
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
        this.k.addUpdateListener(new k12(this, log, log2, (byte) 5));
        this.k.addListener(new so4((Object) this, (byte) 7));
        this.k.start();
    }

    public final void m() {
        zo9 zo9Var = this.n;
        if (zo9Var != null) {
            zo9Var.a.unregisterObserver(this.v);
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
        ii5 ii5Var = this.c;
        boolean z = ii5Var.j;
        boolean z2 = ii5Var.k;
        int i = ii5Var.m;
        fi5 fi5Var = this.b;
        fi5Var.K(ii5Var);
        if (ii5Var.l <= 0 || ii5Var.j != z || ii5Var.k != z2 || ii5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? fi5Var.I(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, ii5Var.l - 1);
            }
        }
        int i3 = ii5Var.v;
        if (i3 >= 0) {
            int i4 = ii5Var.w;
            if (!ii5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : ii5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (ii5Var.m(i4, i2) / i4) - iArr[1];
                    ii5Var.x -= ii5Var.n(i3) * i5;
                    ii5Var.y -= ii5Var.n(i4) * m2;
                    ii5Var.z -= i5 - m2;
                }
                float b = ii5Var.b(ii5Var.x, i3);
                float b2 = ii5Var.b(ii5Var.y, i4);
                if (b != ii5Var.x || b2 != ii5Var.y) {
                    ii5Var.x = b;
                    ii5Var.y = b2;
                    ii5Var.z = Math.round(((b - b2) * 2.0f) / (ii5Var.n(i4) + ii5Var.n(i3)));
                }
                ii5Var.u = ii5Var.t == i3 ? ii5Var.x : ii5Var.y;
            }
            ii5Var.o(ii5Var.B);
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
        this.b.t();
    }

    public gi5(q1b q1bVar, fi5 fi5Var, int[] iArr) {
        this(q1bVar, fi5Var, new ii5(iArr));
    }
}
