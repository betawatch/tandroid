// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ci5 {
    public final un9 a;
    public final bi5 b;
    public final ei5 c;
    public final di5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public zn9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final ai5 v;
    public final w85 w;

    public ci5(un9 un9Var, bi5 bi5Var, ei5 ei5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new ai5(this, (byte) 0);
        this.w = new w85(this, (byte) 10);
        this.a = un9Var;
        this.b = bi5Var;
        this.c = ei5Var;
        this.d = new di5(un9Var, this);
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
        un9 un9Var = this.a;
        un9Var.I0();
        bi5 bi5Var = this.b;
        ei5 ei5Var = this.c;
        bi5Var.K(ei5Var);
        if (ei5Var.l > 0) {
            int S = bi5Var.S();
            this.g = S;
            this.f = S;
            if (ei5Var.g(S) < 0) {
                return false;
            }
            int childCount = un9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = un9Var.getChildAt(i2);
                int c = bi5Var.c(childAt);
                if (c != Integer.MIN_VALUE) {
                    if (c == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (c == -2) {
                        top = childAt.getTop() + ei5Var.m;
                        break;
                    }
                    if (c >= 0) {
                        if (c < ei5Var.l) {
                            i = (ei5Var.k ? 1 : 0) + c;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (ei5Var.m(i3, c) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = ei5Var.n(i3) * (r7 / i3);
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
                boolean g = bi5Var.g();
                float max = Math.max(bi5Var.M(), f3);
                float height = un9Var.getHeight();
                ei5Var.o = g;
                ei5Var.p = max;
                ei5Var.q = height;
                ei5Var.r = f;
                ei5Var.s = f2;
                ei5Var.t = this.f;
                ei5Var.u = f3;
                ei5Var.v = -1;
                ei5Var.o(ei5Var.d[r12]);
                this.i = ei5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                zn9 adapter = un9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                bi5Var.F();
                bi5Var.E();
                un9Var.invalidate();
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
        ei5 ei5Var = this.c;
        int i = ei5Var.G > 0.0f ? ei5Var.w : ei5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        un9 un9Var = this.a;
        float height = un9Var.getHeight();
        int[] iArr = this.m;
        if (ei5Var.h(height, iArr)) {
            int childCount = un9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int c = this.b.c(un9Var.getChildAt(i4));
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
        ei5 ei5Var = this.c;
        o(false, ei5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = ei5Var.c(0) == this.j ? 0 : 1;
        float a = ei5Var.a(i2);
        un9 un9Var = this.a;
        float height = un9Var.getHeight();
        int[] iArr = this.m;
        if (ei5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            ei5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        un9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            di5 di5Var = this.d;
            if (di5Var.e == 2) {
                di5Var.e = (byte) 3;
                di5Var.g = -1;
                di5Var.f = -1;
            }
            ei5 ei5Var = this.c;
            this.j = ei5Var.j(ei5Var.B);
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
        un9 un9Var = this.a;
        if (!z) {
            this.p = true;
            un9Var.postOnAnimation(this.w);
        }
        un9Var.invalidate();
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
        ei5 ei5Var = this.c;
        int[] iArr = this.m;
        if (!ei5Var.h(height, iArr)) {
            a(ei5.i(ei5Var.a(0), ei5Var.a(1), ei5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = ei5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        ei5Var.l(i2, i, fArr);
        a(ei5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        ei5 ei5Var = this.c;
        int i = ei5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = ei5Var.G < 0.5f ? 0 : 1;
            int c = ei5Var.c(i3);
            int k = ei5Var.k(c, (Math.max(0, (int) Math.floor((ei5Var.s - ei5Var.a(i3)) / ei5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((ei5Var.r - ei5Var.H) / ei5Var.E)) - (i3 == 0 ? ei5Var.A : 0))));
            if (ei5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = ei5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < ei5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.o(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = ei5Var.c(i6);
            int m = ei5Var.v < 0 ? -1 : ei5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        ei5 ei5Var = this.c;
        float f = ei5Var.B;
        float f2 = ei5Var.d[i];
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
        this.k.addUpdateListener(new i12(this, log, log2, (byte) 5));
        this.k.addListener(new qo4((Object) this, (byte) 7));
        this.k.start();
    }

    public final void m() {
        zn9 zn9Var = this.n;
        if (zn9Var != null) {
            zn9Var.a.unregisterObserver(this.v);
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
        ei5 ei5Var = this.c;
        boolean z = ei5Var.j;
        boolean z2 = ei5Var.k;
        int i = ei5Var.m;
        bi5 bi5Var = this.b;
        bi5Var.K(ei5Var);
        if (ei5Var.l <= 0 || ei5Var.j != z || ei5Var.k != z2 || ei5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? bi5Var.I(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, ei5Var.l - 1);
            }
        }
        int i3 = ei5Var.v;
        if (i3 >= 0) {
            int i4 = ei5Var.w;
            if (!ei5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : ei5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (ei5Var.m(i4, i2) / i4) - iArr[1];
                    ei5Var.x -= ei5Var.n(i3) * i5;
                    ei5Var.y -= ei5Var.n(i4) * m2;
                    ei5Var.z -= i5 - m2;
                }
                float b = ei5Var.b(ei5Var.x, i3);
                float b2 = ei5Var.b(ei5Var.y, i4);
                if (b != ei5Var.x || b2 != ei5Var.y) {
                    ei5Var.x = b;
                    ei5Var.y = b2;
                    ei5Var.z = Math.round(((b - b2) * 2.0f) / (ei5Var.n(i4) + ei5Var.n(i3)));
                }
                ei5Var.u = ei5Var.t == i3 ? ei5Var.x : ei5Var.y;
            }
            ei5Var.o(ei5Var.B);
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

    public ci5(q0b q0bVar, bi5 bi5Var, int[] iArr) {
        this(q0bVar, bi5Var, new ei5(iArr));
    }
}
