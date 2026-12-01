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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class ul0 extends z05 implements vsb {
    private static Path i0 = new Path();
    public int E;
    public int F;
    public int G;
    public int H;
    public float I;
    public float K;
    public int L;
    public int M;
    public x15 P;
    public x15 Q;
    public boolean R;
    public final tl0 S;
    public ol0 T;
    public boolean U;
    public float V;
    public float W;
    public float X;
    public boolean Y;
    public int Z;
    public ezd a0;
    public boolean b0;
    public c25 c0;
    public boolean d0;
    public final rl0 e0;
    public final c25 f;
    public pl0 f0;
    public ql0 g0;
    public final c25 h;
    public sl0 h0;
    public final c25 n;
    public c25 r;
    public ml0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float J = -1.0f;
    public int N = aub.b;
    public final a25 O = new a25();

    public ul0(c25 c25Var, c25 c25Var2, c25 c25Var3) {
        tl0 tl0Var = new tl0();
        this.S = tl0Var;
        this.X = 1.0f;
        this.Z = k15.I;
        this.b0 = true;
        this.e0 = new rl0(this);
        this.f = c25Var;
        this.h = c25Var2;
        this.n = c25Var3;
        b25 b25Var = this.b;
        if (!b25Var.a) {
            c25Var = c25Var3;
        } else if (!this.Y || !b25Var.b || Build.VERSION.SDK_INT < 33) {
            c25Var = c25Var2;
        }
        this.r = c25Var;
        tl0Var.i = gl.O(1.0f);
        tl0Var.j = gl.O(0.6666667f);
        this.V = gl.O(1.0f);
        this.W = gl.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (v2f.a(fArr)) {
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

    public static c25 w(c25 c25Var) {
        while (c25Var instanceof i25) {
            c25Var = ((i25) c25Var).a;
        }
        return c25Var;
    }

    @Override // z05
    public final void a() {
        ezd p = p();
        sl0 sl0Var = this.h0;
        if (p != sl0Var || sl0Var == null) {
            return;
        }
        sl0Var.e();
    }

    @Override // z05
    public final void b(Rect rect) {
        rect.set(this.S.m);
    }

    @Override // z05
    public final int c() {
        return this.L;
    }

    @Override // z05
    public final int d() {
        return this.M;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        c25 c25Var;
        int i = aub.b;
        if (this.N != i) {
            this.N = i;
            try {
                updateColors();
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        int i2 = k15.I;
        if (this.Z != i2) {
            this.Z = i2;
            b25 f = k15.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        tl0 tl0Var = this.S;
        if (tl0Var.m.isEmpty()) {
            return;
        }
        ezd p = p();
        c25 c25Var2 = this.r;
        if (p == this.h0 && !canvas.isHardwareAccelerated()) {
            c25 w = w(w(this.r));
            if (Build.VERSION.SDK_INT >= 29 && (w instanceof h25) && (c25Var = ((h25) w).a) != null) {
                w = w(c25Var);
            }
            c25Var2 = w;
            p = k(c25Var2);
        }
        p.b(canvas, c25Var2);
        float f2 = this.c / 255.0f;
        Rect rect = tl0Var.m;
        boolean e2 = tl0Var.e();
        a25 a25Var = this.O;
        if (!e2) {
            a25Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, tl0Var.b, n(), f2);
            return;
        }
        Path path = tl0Var.k;
        long j = tl0Var.x;
        float f3 = rect.left;
        float f4 = rect.top;
        float f5 = rect.right;
        float f6 = rect.bottom;
        x15 n = n();
        a25Var.getClass();
        float f7 = f6 - f4;
        if (f5 - f3 < 1.0f || f7 < 1.0f || f2 <= 0.0f) {
            return;
        }
        if (n.a()) {
            a25Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
        }
        if (n.a > 0.05f) {
            int i3 = n.b;
            if ((i3 >>> 24) != 0) {
                a25Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
            }
        }
        if (n.c > 0.05f) {
            int i4 = n.d;
            if ((i4 >>> 24) != 0) {
                a25Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
            }
        }
        if (n.k > 0.05f) {
            int i5 = n.l;
            if ((i5 >>> 24) != 0) {
                a25Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
            }
        }
    }

    @Override // z05
    public final boolean e() {
        ezd p = p();
        sl0 sl0Var = this.h0;
        return p != sl0Var || sl0Var == null || sl0Var.c();
    }

    @Override // z05
    public final void f(int i) {
        sl0 sl0Var = this.h0;
        if (sl0Var != null) {
            sl0Var.f(i / 255.0f);
        }
    }

    @Override // z05
    public final void g(b25 b25Var) {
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
        tl0 tl0Var = this.S;
        boolean e = tl0Var.e();
        float[] fArr = tl0Var.b;
        if (!e) {
            l(outline, tl0Var.m, fArr);
        } else if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(tl0Var.k);
        } else {
            RectF rectF = tl0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        tl0 tl0Var = this.S;
        int i = tl0Var.d;
        rect.set(i, i, i, i);
        return tl0Var.e;
    }

    @Override // z05
    public final void h() {
        sl0 sl0Var = this.h0;
        if (sl0Var != null) {
            sl0Var.h = true;
        }
    }

    @Override // z05
    public final boolean j() {
        ezd p = p();
        sl0 sl0Var = this.h0;
        return p == sl0Var && sl0Var != null;
    }

    public final ezd k(c25 c25Var) {
        c25 w = w(c25Var);
        if (Color.alpha(this.y) == 255 || (w instanceof e25)) {
            return this.e0;
        }
        if (w instanceof d25) {
            pl0 pl0Var = this.f0;
            if (pl0Var != null) {
                return pl0Var;
            }
            pl0 pl0Var2 = new pl0(this);
            this.f0 = pl0Var2;
            return pl0Var2;
        }
        ql0 ql0Var = this.g0;
        if (ql0Var != null) {
            return ql0Var;
        }
        ql0 ql0Var2 = new ql0(this);
        this.g0 = ql0Var2;
        return ql0Var2;
    }

    public final Path m() {
        return this.S.k;
    }

    public final x15 n() {
        x15 x15Var;
        x15 x15Var2 = this.P;
        if (x15Var2 != null) {
            return x15Var2;
        }
        x15 x15Var3 = this.Q;
        if (x15Var3 != null) {
            return x15Var3;
        }
        boolean z = this.R;
        tl0 tl0Var = this.S;
        if (z) {
            float f = tl0Var.i;
            int i = this.E;
            x15Var = new x15(0.0f, 0, 0.0f, 0, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f, (f + tl0Var.j) / 2.0f, yn2.f(0.5f, i, this.F));
        } else {
            x15Var = new x15(tl0Var.i, this.E, tl0Var.j, this.F, this.I, this.H, 1.0f, 1.0f, 1.0f, 0.0f);
        }
        this.Q = x15Var;
        return x15Var;
    }

    public final void o() {
        sl0 sl0Var = this.h0;
        if (sl0Var != null) {
            sl0Var.d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        tl0 tl0Var = this.S;
        tl0Var.a.set(rect);
        tl0Var.a();
        o();
    }

    public final ezd p() {
        ezd ezdVar;
        if (this.b0) {
            b25 b25Var = this.b;
            c25 c25Var = !b25Var.a ? this.n : (this.Y && b25Var.b && Build.VERSION.SDK_INT >= 33) ? this.f : this.h;
            if (this.r != c25Var) {
                this.r = c25Var;
                sl0 sl0Var = this.h0;
                if (sl0Var != null) {
                    sl0Var.h = true;
                }
            }
        }
        c25 w = w(this.r);
        boolean z = Color.alpha(this.y) == 255;
        ezd ezdVar2 = this.a0;
        if (ezdVar2 != null && !this.b0 && this.c0 == w && this.d0 == z) {
            return ezdVar2;
        }
        this.b0 = false;
        this.c0 = w;
        this.d0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || !(this.r instanceof vl0) || (w instanceof e25) || (w instanceof d25)) {
            ezdVar = k(w);
        } else {
            sl0 sl0Var2 = this.h0;
            ezdVar = sl0Var2;
            if (sl0Var2 == null) {
                sl0 sl0Var3 = new sl0(this);
                sl0Var3.g(this.s);
                sl0Var3.f(this.c / 255.0f);
                sl0Var3.d();
                this.h0 = sl0Var3;
                ezdVar = sl0Var3;
            }
        }
        sl0 sl0Var4 = this.h0;
        if (sl0Var4 != null) {
            sl0Var4.h(ezdVar == sl0Var4 && this.Y && this.b.b && i >= 33);
        }
        ezd ezdVar3 = this.a0;
        if (ezdVar3 != ezdVar && ezdVar3 != null) {
            ezdVar3.a();
        }
        this.a0 = ezdVar;
        return ezdVar;
    }

    public final void q(ml0 ml0Var) {
        this.w = ml0Var;
        if (this.J < 0.0f) {
            this.J = this.V;
            this.K = this.W;
        }
        updateColors();
        if (ml0Var instanceof zl0) {
            zl0 zl0Var = (zl0) ml0Var;
            float f = zl0Var.f;
            float f2 = zl0Var.h;
            tl0 tl0Var = this.S;
            tl0Var.i = f;
            tl0Var.j = f2;
            this.Q = null;
            float c = zl0Var.c();
            float b = zl0Var.b();
            this.V = c;
            this.W = b;
        }
    }

    public final void r(int i) {
        tl0 tl0Var = this.S;
        if (tl0Var.d != i) {
            tl0Var.d = i;
            tl0Var.a();
            o();
        }
    }

    public final void s(float f) {
        tl0 tl0Var = this.S;
        Arrays.fill(tl0Var.b, f);
        Arrays.fill(tl0Var.c, f);
        tl0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        tl0 tl0Var = this.S;
        float[] fArr = tl0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        tl0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        tl0 tl0Var = this.S;
        float[] fArr = tl0Var.b;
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
        float[] fArr2 = tl0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        tl0Var.a();
        o();
    }

    @Override // z05
    public final void updateColors() {
        this.N = aub.b;
        ml0 ml0Var = this.w;
        if (ml0Var != null) {
            if (ml0Var instanceof nl0) {
                ((nl0) ml0Var).d();
            }
            this.y = this.w.K1();
            this.x = this.w.r1();
            this.E = this.w.V();
            this.F = this.w.u0();
            this.G = this.w.h1();
            this.H = this.w.g0();
            this.I = this.w.g1();
            ml0 ml0Var2 = this.w;
            if (ml0Var2 instanceof zl0) {
                zl0 zl0Var = (zl0) ml0Var2;
                float c = zl0Var.c();
                float b = zl0Var.b();
                this.V = c;
                this.W = b;
            } else if (ml0Var2.y0() >= 0.0f) {
                float y0 = this.w.y0();
                float w0 = this.w.w0();
                this.V = y0;
                this.W = w0;
            } else {
                float f = this.J;
                if (f >= 0.0f) {
                    float f2 = this.K;
                    this.V = f;
                    this.W = f2;
                }
            }
            this.Q = null;
            sl0 sl0Var = this.h0;
            if (sl0Var != null) {
                sl0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.S.f = i;
        o();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
