// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import j$.util.Objects;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class gm0 extends s15 implements otb {
    private static Path i0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public int L;
    public int M;
    public q25 P;
    public q25 Q;
    public boolean R;
    public final fm0 S;
    public am0 T;
    public boolean U;
    public float V;
    public float W;
    public float X;
    public boolean Y;
    public int Z;
    public e0e a0;
    public boolean b0;
    public v25 c0;
    public boolean d0;
    public final dm0 e0;
    public final v25 f;
    public bm0 f0;
    public cm0 g0;
    public final v25 h;
    public em0 h0;
    public final v25 n;
    public v25 r;
    public yl0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int N = uub.b;
    public final t25 O = new t25();

    public gm0(v25 v25Var, v25 v25Var2, v25 v25Var3) {
        fm0 fm0Var = new fm0();
        this.S = fm0Var;
        this.X = 1.0f;
        this.Z = d25.I;
        this.b0 = true;
        this.e0 = new dm0(this);
        this.f = v25Var;
        this.h = v25Var2;
        this.n = v25Var3;
        u25 u25Var = this.b;
        if (!u25Var.a) {
            v25Var = v25Var3;
        } else if (!this.Y || !u25Var.b || Build.VERSION.SDK_INT < 33) {
            v25Var = v25Var2;
        }
        this.r = v25Var;
        fm0Var.i = ol.O(1.0f);
        fm0Var.j = ol.O(0.6666667f);
        this.V = ol.O(1.0f);
        this.W = ol.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (t3f.a(fArr)) {
            outline.setRoundRect(rect, Math.min(fArr[0], Math.min(rect.width(), rect.height()) / 2.0f));
            return;
        }
        Path path = i0;
        if (path == null) {
            i0 = new Path();
        } else {
            path.rewind();
        }
        i0.addRoundRect(rect.left, rect.top, rect.right, rect.bottom, fArr, Path.Direction.CW);
        outline.setConvexPath(i0);
    }

    public static v25 w(v25 v25Var) {
        while (v25Var instanceof b35) {
            v25Var = ((b35) v25Var).a;
        }
        return v25Var;
    }

    @Override // s15
    public final void a() {
        e0e p = p();
        em0 em0Var = this.h0;
        if (p != em0Var || em0Var == null) {
            return;
        }
        em0Var.e();
    }

    @Override // s15
    public final void b(Rect rect) {
        rect.set(this.S.m);
    }

    @Override // s15
    public final int c() {
        return this.L;
    }

    @Override // s15
    public final int d() {
        return this.M;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        v25 v25Var;
        int i = uub.b;
        if (this.N != i) {
            this.N = i;
            try {
                updateColors();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
        int i2 = d25.I;
        if (this.Z != i2) {
            this.Z = i2;
            u25 f = d25.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        fm0 fm0Var = this.S;
        if (fm0Var.m.isEmpty()) {
            return;
        }
        e0e p = p();
        v25 v25Var2 = this.r;
        if (p == this.h0 && !canvas.isHardwareAccelerated()) {
            v25 w = w(w(this.r));
            if (Build.VERSION.SDK_INT >= 29 && (w instanceof a35) && (v25Var = ((a35) w).a) != null) {
                w = w(v25Var);
            }
            v25Var2 = w;
            p = k(v25Var2);
        }
        p.b(canvas, v25Var2);
        float f2 = this.c / 255.0f;
        Rect rect = fm0Var.m;
        boolean e2 = fm0Var.e();
        t25 t25Var = this.O;
        if (!e2) {
            t25Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, fm0Var.b, n(), f2);
            return;
        }
        Path path = fm0Var.k;
        long j = fm0Var.x;
        float f3 = rect.left;
        float f4 = rect.top;
        float f5 = rect.right;
        float f6 = rect.bottom;
        q25 n = n();
        t25Var.getClass();
        float f7 = f6 - f4;
        if (f5 - f3 < 1.0f || f7 < 1.0f || f2 <= 0.0f) {
            return;
        }
        if (n.a()) {
            t25Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
        }
        if (n.a > 0.05f) {
            int i3 = n.b;
            if ((i3 >>> 24) != 0) {
                t25Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
            }
        }
        if (n.c > 0.05f) {
            int i4 = n.d;
            if ((i4 >>> 24) != 0) {
                t25Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
            }
        }
        if (n.k > 0.05f) {
            int i5 = n.l;
            if ((i5 >>> 24) != 0) {
                t25Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
            }
        }
    }

    @Override // s15
    public final boolean e() {
        e0e p = p();
        em0 em0Var = this.h0;
        return p != em0Var || em0Var == null || em0Var.c();
    }

    @Override // s15
    public final void f(int i) {
        em0 em0Var = this.h0;
        if (em0Var != null) {
            em0Var.f(i / 255.0f);
        }
    }

    @Override // s15
    public final void g(u25 u25Var) {
        this.b0 = true;
        updateColors();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        fm0 fm0Var = this.S;
        boolean e = fm0Var.e();
        float[] fArr = fm0Var.b;
        if (!e) {
            l(outline, fm0Var.m, fArr);
        } else if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(fm0Var.k);
        } else {
            RectF rectF = fm0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        fm0 fm0Var = this.S;
        int i = fm0Var.d;
        rect.set(i, i, i, i);
        return fm0Var.e;
    }

    @Override // s15
    public final void h() {
        em0 em0Var = this.h0;
        if (em0Var != null) {
            em0Var.h = true;
        }
    }

    @Override // s15
    public final boolean j() {
        e0e p = p();
        em0 em0Var = this.h0;
        return p == em0Var && em0Var != null;
    }

    public final e0e k(v25 v25Var) {
        v25 w = w(v25Var);
        if (Color.alpha(this.y) == 255 || (w instanceof x25)) {
            return this.e0;
        }
        if (w instanceof w25) {
            bm0 bm0Var = this.f0;
            if (bm0Var != null) {
                return bm0Var;
            }
            bm0 bm0Var2 = new bm0(this);
            this.f0 = bm0Var2;
            return bm0Var2;
        }
        cm0 cm0Var = this.g0;
        if (cm0Var != null) {
            return cm0Var;
        }
        cm0 cm0Var2 = new cm0(this);
        this.g0 = cm0Var2;
        return cm0Var2;
    }

    public final Path m() {
        return this.S.k;
    }

    public final q25 n() {
        q25 q25Var;
        q25 q25Var2 = this.P;
        if (q25Var2 != null) {
            return q25Var2;
        }
        q25 q25Var3 = this.Q;
        if (q25Var3 != null) {
            return q25Var3;
        }
        boolean z = this.R;
        fm0 fm0Var = this.S;
        if (z) {
            float f = fm0Var.i;
            int i = this.E;
            q25Var = new q25(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + fm0Var.j) / 2.0f, lo2.f(0.5f, i, this.F));
        } else {
            q25Var = new q25(fm0Var.i, this.E, fm0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
        }
        this.Q = q25Var;
        return q25Var;
    }

    public final void o() {
        em0 em0Var = this.h0;
        if (em0Var != null) {
            em0Var.d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        fm0 fm0Var = this.S;
        fm0Var.a.set(rect);
        fm0Var.a();
        o();
    }

    public final e0e p() {
        e0e e0eVar;
        if (this.b0) {
            u25 u25Var = this.b;
            v25 v25Var = !u25Var.a ? this.n : (this.Y && u25Var.b && Build.VERSION.SDK_INT >= 33) ? this.f : this.h;
            if (this.r != v25Var) {
                this.r = v25Var;
                em0 em0Var = this.h0;
                if (em0Var != null) {
                    em0Var.h = true;
                }
            }
        }
        v25 w = w(this.r);
        boolean z = Color.alpha(this.y) == 255;
        e0e e0eVar2 = this.a0;
        if (e0eVar2 != null && !this.b0 && this.c0 == w && this.d0 == z) {
            return e0eVar2;
        }
        this.b0 = false;
        this.c0 = w;
        this.d0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || !(this.r instanceof hm0) || (w instanceof x25) || (w instanceof w25)) {
            e0eVar = k(w);
        } else {
            em0 em0Var2 = this.h0;
            e0eVar = em0Var2;
            if (em0Var2 == null) {
                em0 em0Var3 = new em0(this);
                em0Var3.g(this.s);
                em0Var3.f(this.c / 255.0f);
                em0Var3.d();
                this.h0 = em0Var3;
                e0eVar = em0Var3;
            }
        }
        em0 em0Var4 = this.h0;
        if (em0Var4 != null) {
            em0Var4.h(e0eVar == em0Var4 && this.Y && this.b.b && i >= 33);
        }
        e0e e0eVar3 = this.a0;
        if (e0eVar3 != e0eVar && e0eVar3 != null) {
            e0eVar3.a();
        }
        this.a0 = e0eVar;
        return e0eVar;
    }

    public final void q(yl0 yl0Var) {
        this.w = yl0Var;
        if (this.J < 0.0f) {
            this.J = this.V;
            this.K = this.W;
        }
        updateColors();
        if (yl0Var instanceof lm0) {
            lm0 lm0Var = (lm0) yl0Var;
            float f = lm0Var.f;
            float f2 = lm0Var.h;
            fm0 fm0Var = this.S;
            fm0Var.i = f;
            fm0Var.j = f2;
            this.Q = null;
            float c = lm0Var.c();
            float b = lm0Var.b();
            this.V = c;
            this.W = b;
        }
    }

    public final void r(int i) {
        fm0 fm0Var = this.S;
        if (fm0Var.d != i) {
            fm0Var.d = i;
            fm0Var.a();
            o();
        }
    }

    public final void s(float f) {
        fm0 fm0Var = this.S;
        Arrays.fill(fm0Var.b, f);
        Arrays.fill(fm0Var.c, f);
        fm0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        fm0 fm0Var = this.S;
        float[] fArr = fm0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        fm0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        fm0 fm0Var = this.S;
        float[] fArr = fm0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        float f5 = z ? 0.0f : f3;
        fArr[5] = f5;
        fArr[4] = f5;
        float f6 = z ? 0.0f : f4;
        fArr[7] = f6;
        fArr[6] = f6;
        float[] fArr2 = fm0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        fm0Var.a();
        o();
    }

    @Override // s15, otb
    public final void updateColors() {
        this.N = uub.b;
        yl0 yl0Var = this.w;
        if (yl0Var != null) {
            if (yl0Var instanceof zl0) {
                ((zl0) yl0Var).d();
            }
            this.y = this.w.Q1();
            this.x = this.w.x1();
            this.E = this.w.V();
            this.F = this.w.v0();
            this.G = this.w.p1();
            this.H = this.w.m0();
            this.I = this.w.m1();
            yl0 yl0Var2 = this.w;
            if (yl0Var2 instanceof lm0) {
                lm0 lm0Var = (lm0) yl0Var2;
                float c = lm0Var.c();
                float b = lm0Var.b();
                this.V = c;
                this.W = b;
            } else if (yl0Var2.B0() >= 0.0f) {
                float B0 = this.w.B0();
                float x0 = this.w.x0();
                this.V = B0;
                this.W = x0;
            } else {
                float f = this.J;
                if (f >= 0.0f) {
                    float f2 = this.K;
                    this.V = f;
                    this.W = f2;
                }
            }
            this.Q = null;
            em0 em0Var = this.h0;
            if (em0Var != null) {
                em0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.S.f = i;
        o();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
