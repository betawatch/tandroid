// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class bb5 {
    public final rb9 a;
    public final ab5 b;
    public final db5 c;
    public final cb5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public vb9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final za5 v;
    public final u65 w;

    public bb5(rb9 rb9Var, ab5 ab5Var, db5 db5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new za5(this, (byte) 0);
        this.w = new u65(this, (byte) 7);
        this.a = rb9Var;
        this.b = ab5Var;
        this.c = db5Var;
        this.d = new cb5(rb9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.n0(f, f2, i, i2);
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
        rb9 rb9Var = this.a;
        rb9Var.I0();
        ab5 ab5Var = this.b;
        db5 db5Var = this.c;
        ab5Var.G1(db5Var);
        if (db5Var.l > 0) {
            int e2 = ab5Var.e2();
            this.g = e2;
            this.f = e2;
            if (db5Var.g(e2) < 0) {
                return false;
            }
            int childCount = rb9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = rb9Var.getChildAt(i2);
                int b = ab5Var.b(childAt);
                if (b != Integer.MIN_VALUE) {
                    if (b == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (b == -2) {
                        top = childAt.getTop() + db5Var.m;
                        break;
                    }
                    if (b >= 0) {
                        if (b < db5Var.l) {
                            i = (db5Var.k ? 1 : 0) + b;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (db5Var.m(i3, b) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = db5Var.n(i3) * (r7 / i3);
                                }
                                f3 = top2 - n;
                            }
                        }
                        i = -1;
                        if (i >= 0) {
                        }
                    } else {
                        if (b <= -3) {
                            i = (-3) - b;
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
                boolean g = ab5Var.g();
                float max = Math.max(ab5Var.W1(), f3);
                float height = rb9Var.getHeight();
                db5Var.o = g;
                db5Var.p = max;
                db5Var.q = height;
                db5Var.r = f;
                db5Var.s = f2;
                db5Var.t = this.f;
                db5Var.u = f3;
                db5Var.v = -1;
                db5Var.o(db5Var.d[r12]);
                this.i = db5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                vb9 adapter = rb9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                ab5Var.f1();
                ab5Var.c1();
                rb9Var.invalidate();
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
                this.b.h2(i, i != this.f);
            }
        }
    }

    public final void d() {
        db5 db5Var = this.c;
        int i = db5Var.G > 0.0f ? db5Var.w : db5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        rb9 rb9Var = this.a;
        float height = rb9Var.getHeight();
        int[] iArr = this.m;
        if (db5Var.h(height, iArr)) {
            int childCount = rb9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int b = this.b.b(rb9Var.getChildAt(i4));
                if (b >= 0) {
                    i2 = Math.min(i2, b);
                    i3 = Math.max(i3, b);
                }
            }
            if (i2 > iArr[0] || i3 < iArr[1]) {
                j();
            }
        }
    }

    public final void e() {
        int i = this.j;
        db5 db5Var = this.c;
        o(false, db5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = db5Var.c(0) == this.j ? 0 : 1;
        float a = db5Var.a(i2);
        rb9 rb9Var = this.a;
        float height = rb9Var.getHeight();
        int[] iArr = this.m;
        if (db5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            db5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        rb9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            cb5 cb5Var = this.d;
            if (cb5Var.e == 2) {
                cb5Var.e = (byte) 3;
                cb5Var.g = -1;
                cb5Var.f = -1;
            }
            db5 db5Var = this.c;
            this.j = db5Var.j(db5Var.B);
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
        rb9 rb9Var = this.a;
        if (!z) {
            this.p = true;
            rb9Var.postOnAnimation(this.w);
        }
        rb9Var.invalidate();
    }

    public final void i() {
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            this.b.h2(i, i != this.f);
        }
    }

    public final void j() {
        this.h = true;
        float height = this.a.getHeight();
        db5 db5Var = this.c;
        int[] iArr = this.m;
        if (!db5Var.h(height, iArr)) {
            a(db5.i(db5Var.a(0), db5Var.a(1), db5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = db5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        db5Var.l(i2, i, fArr);
        a(db5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        db5 db5Var = this.c;
        int i = db5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = db5Var.G < 0.5f ? 0 : 1;
            int c = db5Var.c(i3);
            int k = db5Var.k(c, (Math.max(0, (int) Math.floor((db5Var.s - db5Var.a(i3)) / db5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((db5Var.r - db5Var.H) / db5Var.E)) - (i3 == 0 ? db5Var.A : 0))));
            if (db5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = db5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < db5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.n(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = db5Var.c(i6);
            int m = db5Var.v < 0 ? -1 : db5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        db5 db5Var = this.c;
        float f = db5Var.B;
        float f2 = db5Var.d[i];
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
        this.k.addUpdateListener(new hy1(this, log, log2, (byte) 5));
        this.k.addListener(new qg4((Object) this, (byte) 8));
        this.k.start();
    }

    public final void m() {
        vb9 vb9Var = this.n;
        if (vb9Var != null) {
            vb9Var.a.unregisterObserver(this.v);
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
        db5 db5Var = this.c;
        boolean z = db5Var.j;
        boolean z2 = db5Var.k;
        int i = db5Var.m;
        ab5 ab5Var = this.b;
        ab5Var.G1(db5Var);
        if (db5Var.l <= 0 || db5Var.j != z || db5Var.k != z2 || db5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? ab5Var.x1(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, db5Var.l - 1);
            }
        }
        int i3 = db5Var.v;
        if (i3 >= 0) {
            int i4 = db5Var.w;
            if (!db5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : db5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (db5Var.m(i4, i2) / i4) - iArr[1];
                    db5Var.x -= db5Var.n(i3) * i5;
                    db5Var.y -= db5Var.n(i4) * m2;
                    db5Var.z -= i5 - m2;
                }
                float b = db5Var.b(db5Var.x, i3);
                float b2 = db5Var.b(db5Var.y, i4);
                if (b != db5Var.x || b2 != db5Var.y) {
                    db5Var.x = b;
                    db5Var.y = b2;
                    db5Var.z = Math.round(((b - b2) * 2.0f) / (db5Var.n(i4) + db5Var.n(i3)));
                }
                db5Var.u = db5Var.t == i3 ? db5Var.x : db5Var.y;
            }
            db5Var.o(db5Var.B);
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
        this.b.l0();
    }

    public bb5(lla llaVar, ab5 ab5Var, int[] iArr) {
        this(llaVar, ab5Var, new db5(iArr));
    }
}
