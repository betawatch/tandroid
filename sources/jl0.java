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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class jl0 extends c05 implements qrb {
    private static Path i0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public int L;
    public int M;
    public z05 P;
    public z05 Q;
    public boolean R;
    public final il0 S;
    public dl0 T;
    public boolean U;
    public float V;
    public float W;
    public float X;
    public boolean Y;
    public int Z;
    public yxd a0;
    public boolean b0;
    public e15 c0;
    public boolean d0;
    public final gl0 e0;
    public final e15 f;
    public el0 f0;
    public fl0 g0;
    public final e15 h;
    public hl0 h0;
    public final e15 n;
    public e15 r;
    public bl0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int N = vsb.b;
    public final c15 O = new c15();

    public jl0(e15 e15Var, e15 e15Var2, e15 e15Var3) {
        il0 il0Var = new il0();
        this.S = il0Var;
        this.X = 1.0f;
        this.Z = n05.G;
        this.b0 = true;
        this.e0 = new gl0(this);
        this.f = e15Var;
        this.h = e15Var2;
        this.n = e15Var3;
        d15 d15Var = this.b;
        if (!d15Var.a) {
            e15Var = e15Var3;
        } else if (!this.Y || !d15Var.b || Build.VERSION.SDK_INT < 33) {
            e15Var = e15Var2;
        }
        this.r = e15Var;
        il0Var.i = hl.O(1.0f);
        il0Var.j = hl.O(0.6666667f);
        this.V = hl.O(1.0f);
        this.W = hl.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (s1f.a(fArr)) {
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

    public static e15 w(e15 e15Var) {
        while (e15Var instanceof k15) {
            e15Var = ((k15) e15Var).a;
        }
        return e15Var;
    }

    @Override // c05
    public final void a() {
        yxd p = p();
        hl0 hl0Var = this.h0;
        if (p != hl0Var || hl0Var == null) {
            return;
        }
        hl0Var.e();
    }

    @Override // c05
    public final void b(Rect rect) {
        rect.set(this.S.m);
    }

    @Override // c05
    public final int c() {
        return this.L;
    }

    @Override // c05
    public final int d() {
        return this.M;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        e15 e15Var;
        int i = vsb.b;
        if (this.N != i) {
            this.N = i;
            try {
                updateColors();
            } catch (Exception e) {
                ed4.g(e, true);
            }
        }
        int i2 = n05.G;
        if (this.Z != i2) {
            this.Z = i2;
            d15 f = n05.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        il0 il0Var = this.S;
        if (il0Var.m.isEmpty()) {
            return;
        }
        yxd p = p();
        e15 e15Var2 = this.r;
        if (p == this.h0 && !canvas.isHardwareAccelerated()) {
            e15 w = w(w(this.r));
            if (Build.VERSION.SDK_INT >= 29 && (w instanceof j15) && (e15Var = ((j15) w).a) != null) {
                w = w(e15Var);
            }
            e15Var2 = w;
            p = k(e15Var2);
        }
        p.b(canvas, e15Var2);
        float f2 = this.c / 255.0f;
        Rect rect = il0Var.m;
        boolean e2 = il0Var.e();
        c15 c15Var = this.O;
        if (!e2) {
            c15Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, il0Var.b, n(), f2);
            return;
        }
        Path path = il0Var.k;
        long j = il0Var.x;
        float f3 = rect.left;
        float f4 = rect.top;
        float f5 = rect.right;
        float f6 = rect.bottom;
        z05 n = n();
        c15Var.getClass();
        float f7 = f6 - f4;
        if (f5 - f3 < 1.0f || f7 < 1.0f || f2 <= 0.0f) {
            return;
        }
        if (n.a()) {
            c15Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
        }
        if (n.a > 0.05f) {
            int i3 = n.b;
            if ((i3 >>> 24) != 0) {
                c15Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
            }
        }
        if (n.c > 0.05f) {
            int i4 = n.d;
            if ((i4 >>> 24) != 0) {
                c15Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
            }
        }
        if (n.k > 0.05f) {
            int i5 = n.l;
            if ((i5 >>> 24) != 0) {
                c15Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
            }
        }
    }

    @Override // c05
    public final boolean e() {
        yxd p = p();
        hl0 hl0Var = this.h0;
        return p != hl0Var || hl0Var == null || hl0Var.c();
    }

    @Override // c05
    public final void f(int i) {
        hl0 hl0Var = this.h0;
        if (hl0Var != null) {
            hl0Var.f(i / 255.0f);
        }
    }

    @Override // c05
    public final void g(d15 d15Var) {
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
        il0 il0Var = this.S;
        boolean e = il0Var.e();
        float[] fArr = il0Var.b;
        if (!e) {
            l(outline, il0Var.m, fArr);
        } else if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(il0Var.k);
        } else {
            RectF rectF = il0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        il0 il0Var = this.S;
        int i = il0Var.d;
        rect.set(i, i, i, i);
        return il0Var.e;
    }

    @Override // c05
    public final void h() {
        hl0 hl0Var = this.h0;
        if (hl0Var != null) {
            hl0Var.h = true;
        }
    }

    @Override // c05
    public final boolean j() {
        yxd p = p();
        hl0 hl0Var = this.h0;
        return p == hl0Var && hl0Var != null;
    }

    public final yxd k(e15 e15Var) {
        e15 w = w(e15Var);
        if (Color.alpha(this.y) == 255 || (w instanceof g15)) {
            return this.e0;
        }
        if (w instanceof f15) {
            el0 el0Var = this.f0;
            if (el0Var != null) {
                return el0Var;
            }
            el0 el0Var2 = new el0(this);
            this.f0 = el0Var2;
            return el0Var2;
        }
        fl0 fl0Var = this.g0;
        if (fl0Var != null) {
            return fl0Var;
        }
        fl0 fl0Var2 = new fl0(this);
        this.g0 = fl0Var2;
        return fl0Var2;
    }

    public final Path m() {
        return this.S.k;
    }

    public final z05 n() {
        z05 z05Var;
        z05 z05Var2 = this.P;
        if (z05Var2 != null) {
            return z05Var2;
        }
        z05 z05Var3 = this.Q;
        if (z05Var3 != null) {
            return z05Var3;
        }
        boolean z = this.R;
        il0 il0Var = this.S;
        if (z) {
            float f = il0Var.i;
            int i = this.E;
            z05Var = new z05(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + il0Var.j) / 2.0f, fn2.f(0.5f, i, this.F));
        } else {
            z05Var = new z05(il0Var.i, this.E, il0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
        }
        this.Q = z05Var;
        return z05Var;
    }

    public final void o() {
        hl0 hl0Var = this.h0;
        if (hl0Var != null) {
            hl0Var.d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        il0 il0Var = this.S;
        il0Var.a.set(rect);
        il0Var.a();
        o();
    }

    public final yxd p() {
        yxd yxdVar;
        if (this.b0) {
            d15 d15Var = this.b;
            e15 e15Var = !d15Var.a ? this.n : (this.Y && d15Var.b && Build.VERSION.SDK_INT >= 33) ? this.f : this.h;
            if (this.r != e15Var) {
                this.r = e15Var;
                hl0 hl0Var = this.h0;
                if (hl0Var != null) {
                    hl0Var.h = true;
                }
            }
        }
        e15 w = w(this.r);
        boolean z = Color.alpha(this.y) == 255;
        yxd yxdVar2 = this.a0;
        if (yxdVar2 != null && !this.b0 && this.c0 == w && this.d0 == z) {
            return yxdVar2;
        }
        this.b0 = false;
        this.c0 = w;
        this.d0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || !(this.r instanceof kl0) || (w instanceof g15) || (w instanceof f15)) {
            yxdVar = k(w);
        } else {
            hl0 hl0Var2 = this.h0;
            yxdVar = hl0Var2;
            if (hl0Var2 == null) {
                hl0 hl0Var3 = new hl0(this);
                hl0Var3.g(this.s);
                hl0Var3.f(this.c / 255.0f);
                hl0Var3.d();
                this.h0 = hl0Var3;
                yxdVar = hl0Var3;
            }
        }
        hl0 hl0Var4 = this.h0;
        if (hl0Var4 != null) {
            hl0Var4.h(yxdVar == hl0Var4 && this.Y && this.b.b && i >= 33);
        }
        yxd yxdVar3 = this.a0;
        if (yxdVar3 != yxdVar && yxdVar3 != null) {
            yxdVar3.a();
        }
        this.a0 = yxdVar;
        return yxdVar;
    }

    public final void q(bl0 bl0Var) {
        this.w = bl0Var;
        if (this.J < 0.0f) {
            this.J = this.V;
            this.K = this.W;
        }
        updateColors();
        if (bl0Var instanceof ol0) {
            ol0 ol0Var = (ol0) bl0Var;
            float f = ol0Var.f;
            float f2 = ol0Var.h;
            il0 il0Var = this.S;
            il0Var.i = f;
            il0Var.j = f2;
            this.Q = null;
            float c = ol0Var.c();
            float b = ol0Var.b();
            this.V = c;
            this.W = b;
        }
    }

    public final void r(int i) {
        il0 il0Var = this.S;
        if (il0Var.d != i) {
            il0Var.d = i;
            il0Var.a();
            o();
        }
    }

    public final void s(float f) {
        il0 il0Var = this.S;
        Arrays.fill(il0Var.b, f);
        Arrays.fill(il0Var.c, f);
        il0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        il0 il0Var = this.S;
        float[] fArr = il0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        il0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        il0 il0Var = this.S;
        float[] fArr = il0Var.b;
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
        float[] fArr2 = il0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        il0Var.a();
        o();
    }

    @Override // c05, qrb
    public final void updateColors() {
        this.N = vsb.b;
        bl0 bl0Var = this.w;
        if (bl0Var != null) {
            if (bl0Var instanceof cl0) {
                ((cl0) bl0Var).d();
            }
            this.y = this.w.Q1();
            this.x = this.w.x1();
            this.E = this.w.X();
            this.F = this.w.x0();
            this.G = this.w.p1();
            this.H = this.w.p0();
            this.I = this.w.m1();
            bl0 bl0Var2 = this.w;
            if (bl0Var2 instanceof ol0) {
                ol0 ol0Var = (ol0) bl0Var2;
                float c = ol0Var.c();
                float b = ol0Var.b();
                this.V = c;
                this.W = b;
            } else if (bl0Var2.D0() >= 0.0f) {
                float D0 = this.w.D0();
                float B0 = this.w.B0();
                this.V = D0;
                this.W = B0;
            } else {
                float f = this.J;
                if (f >= 0.0f) {
                    float f2 = this.K;
                    this.V = f;
                    this.W = f2;
                }
            }
            this.Q = null;
            hl0 hl0Var = this.h0;
            if (hl0Var != null) {
                hl0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.S.f = i;
        o();
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
