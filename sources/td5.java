// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class td5 {
    public final kf9 a;
    public final sd5 b;
    public final vd5 c;
    public final ud5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public of9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final rd5 v;
    public final r45 w;

    public td5(kf9 kf9Var, sd5 sd5Var, vd5 vd5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new rd5(this, (byte) 0);
        this.w = new r45(this, (byte) 10);
        this.a = kf9Var;
        this.b = sd5Var;
        this.c = vd5Var;
        this.d = new ud5(kf9Var, this);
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
        kf9 kf9Var = this.a;
        kf9Var.I0();
        sd5 sd5Var = this.b;
        vd5 vd5Var = this.c;
        sd5Var.q0(vd5Var);
        if (vd5Var.l > 0) {
            int y0 = sd5Var.y0();
            this.g = y0;
            this.f = y0;
            if (vd5Var.g(y0) < 0) {
                return false;
            }
            int childCount = kf9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = kf9Var.getChildAt(i2);
                int d = sd5Var.d(childAt);
                if (d != Integer.MIN_VALUE) {
                    if (d == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (d == -2) {
                        top = childAt.getTop() + vd5Var.m;
                        break;
                    }
                    if (d >= 0) {
                        if (d < vd5Var.l) {
                            i = (vd5Var.k ? 1 : 0) + d;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (vd5Var.m(i3, d) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = vd5Var.n(i3) * (r7 / i3);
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
                boolean i4 = sd5Var.i();
                float max = Math.max(sd5Var.s0(), f3);
                float height = kf9Var.getHeight();
                vd5Var.o = i4;
                vd5Var.p = max;
                vd5Var.q = height;
                vd5Var.r = f;
                vd5Var.s = f2;
                vd5Var.t = this.f;
                vd5Var.u = f3;
                vd5Var.v = -1;
                vd5Var.o(vd5Var.d[r12]);
                this.i = vd5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                of9 adapter = kf9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                sd5Var.X();
                sd5Var.T();
                kf9Var.invalidate();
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
                this.b.E0(i, i != this.f);
            }
        }
    }

    public final void d() {
        vd5 vd5Var = this.c;
        int i = vd5Var.G > 0.0f ? vd5Var.w : vd5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        kf9 kf9Var = this.a;
        float height = kf9Var.getHeight();
        int[] iArr = this.m;
        if (vd5Var.h(height, iArr)) {
            int childCount = kf9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int d = this.b.d(kf9Var.getChildAt(i4));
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
        vd5 vd5Var = this.c;
        o(false, vd5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = vd5Var.c(0) == this.j ? 0 : 1;
        float a = vd5Var.a(i2);
        kf9 kf9Var = this.a;
        float height = kf9Var.getHeight();
        int[] iArr = this.m;
        if (vd5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            vd5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        kf9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            ud5 ud5Var = this.d;
            if (ud5Var.e == 2) {
                ud5Var.e = (byte) 3;
                ud5Var.g = -1;
                ud5Var.f = -1;
            }
            vd5 vd5Var = this.c;
            this.j = vd5Var.j(vd5Var.B);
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
        kf9 kf9Var = this.a;
        if (!z) {
            this.p = true;
            kf9Var.postOnAnimation(this.w);
        }
        kf9Var.invalidate();
    }

    public final void i() {
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            this.b.E0(i, i != this.f);
        }
    }

    public final void j() {
        this.h = true;
        float height = this.a.getHeight();
        vd5 vd5Var = this.c;
        int[] iArr = this.m;
        if (!vd5Var.h(height, iArr)) {
            a(vd5.i(vd5Var.a(0), vd5Var.a(1), vd5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = vd5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        vd5Var.l(i2, i, fArr);
        a(vd5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        vd5 vd5Var = this.c;
        int i = vd5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = vd5Var.G < 0.5f ? 0 : 1;
            int c = vd5Var.c(i3);
            int k = vd5Var.k(c, (Math.max(0, (int) Math.floor((vd5Var.s - vd5Var.a(i3)) / vd5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((vd5Var.r - vd5Var.H) / vd5Var.E)) - (i3 == 0 ? vd5Var.A : 0))));
            if (vd5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = vd5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < vd5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.q(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = vd5Var.c(i6);
            int m = vd5Var.v < 0 ? -1 : vd5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        vd5 vd5Var = this.c;
        float f = vd5Var.B;
        float f2 = vd5Var.d[i];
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
        this.k.addUpdateListener(new iz1(this, log, log2, (byte) 5));
        this.k.addListener(new ti4((Object) this, (byte) 8));
        this.k.start();
    }

    public final void m() {
        of9 of9Var = this.n;
        if (of9Var != null) {
            of9Var.a.unregisterObserver(this.v);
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
        vd5 vd5Var = this.c;
        boolean z = vd5Var.j;
        boolean z2 = vd5Var.k;
        int i = vd5Var.m;
        sd5 sd5Var = this.b;
        sd5Var.q0(vd5Var);
        if (vd5Var.l <= 0 || vd5Var.j != z || vd5Var.k != z2 || vd5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? sd5Var.d0(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, vd5Var.l - 1);
            }
        }
        int i3 = vd5Var.v;
        if (i3 >= 0) {
            int i4 = vd5Var.w;
            if (!vd5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : vd5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (vd5Var.m(i4, i2) / i4) - iArr[1];
                    vd5Var.x -= vd5Var.n(i3) * i5;
                    vd5Var.y -= vd5Var.n(i4) * m2;
                    vd5Var.z -= i5 - m2;
                }
                float b = vd5Var.b(vd5Var.x, i3);
                float b2 = vd5Var.b(vd5Var.y, i4);
                if (b != vd5Var.x || b2 != vd5Var.y) {
                    vd5Var.x = b;
                    vd5Var.y = b2;
                    vd5Var.z = Math.round(((b - b2) * 2.0f) / (vd5Var.n(i4) + vd5Var.n(i3)));
                }
                vd5Var.u = vd5Var.t == i3 ? vd5Var.x : vd5Var.y;
            }
            vd5Var.o(vd5Var.B);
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
        this.b.F();
    }

    public td5(lqa lqaVar, sd5 sd5Var, int[] iArr) {
        this(lqaVar, sd5Var, new vd5(iArr));
    }
}
