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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class eo0 extends t95 implements ypd {
    private static Path l0 = new Path();
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public float N;
    public int O;
    public int P;
    public qa5 S;
    public qa5 T;
    public boolean U;
    public final do0 V;
    public yn0 W;
    public boolean X;
    public float Y;
    public float Z;
    public float a0;
    public boolean b0;
    public int c0;
    public c0g d0;
    public boolean e0;
    public final va5 f;
    public va5 f0;
    public boolean g0;
    public final va5 h;
    public final bo0 h0;
    public zn0 i0;
    public ao0 j0;
    public co0 k0;
    public final va5 n;
    public va5 r;
    public wn0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float M = -1.0f;
    public int Q = hrd.b;
    public final ta5 R = new ta5();

    public eo0(va5 va5Var, va5 va5Var2, va5 va5Var3) {
        do0 do0Var = new do0();
        this.V = do0Var;
        this.a0 = 1.0f;
        this.c0 = da5.I;
        this.e0 = true;
        this.h0 = new bo0(this);
        this.f = va5Var;
        this.h = va5Var2;
        this.n = va5Var3;
        ua5 ua5Var = this.b;
        if (!ua5Var.a) {
            va5Var = va5Var3;
        } else if (!this.b0 || !ua5Var.b || Build.VERSION.SDK_INT < 33) {
            va5Var = va5Var2;
        }
        this.r = va5Var;
        do0Var.i = an.O(1.0f);
        do0Var.j = an.O(0.6666667f);
        this.Y = an.O(1.0f);
        this.Z = an.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (s3h.a(fArr)) {
            outline.setRoundRect(rect, Math.min(fArr[0], Math.min(rect.width(), rect.height()) / 2.0f));
            return;
        }
        Path path = l0;
        if (path == null) {
            l0 = new Path();
        } else {
            path.rewind();
        }
        l0.addRoundRect(rect.left, rect.top, rect.right, rect.bottom, fArr, Path.Direction.CW);
        outline.setConvexPath(l0);
    }

    public static va5 w(va5 va5Var) {
        while (va5Var instanceof fb5) {
            va5Var = ((fb5) va5Var).a;
        }
        return va5Var;
    }

    @Override // t95
    public final void a() {
        c0g p = p();
        co0 co0Var = this.k0;
        if (p != co0Var || co0Var == null) {
            return;
        }
        co0Var.e();
    }

    @Override // t95
    public final void b(Rect rect) {
        rect.set(this.V.m);
    }

    @Override // t95
    public final int c() {
        return this.O;
    }

    @Override // t95
    public final int d() {
        return this.P;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        va5 va5Var;
        int i = hrd.b;
        if (this.Q != i) {
            this.Q = i;
            try {
                updateColors();
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        int i2 = da5.I;
        if (this.c0 != i2) {
            this.c0 = i2;
            ua5 f = da5.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        do0 do0Var = this.V;
        if (do0Var.m.isEmpty()) {
            return;
        }
        c0g p = p();
        va5 va5Var2 = this.r;
        if (p == this.k0 && !canvas.isHardwareAccelerated()) {
            va5 w = w(w(this.r));
            if (Build.VERSION.SDK_INT >= 29 && (w instanceof eb5) && (va5Var = ((eb5) w).a) != null) {
                w = w(va5Var);
            }
            va5Var2 = w;
            p = k(va5Var2);
        }
        p.b(canvas, va5Var2);
        float f2 = this.c / 255.0f;
        Rect rect = do0Var.m;
        boolean e2 = do0Var.e();
        ta5 ta5Var = this.R;
        if (!e2) {
            ta5Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, do0Var.b, n(), f2);
            return;
        }
        Path path = do0Var.k;
        long j = do0Var.x;
        float f3 = rect.left;
        float f4 = rect.top;
        float f5 = rect.right;
        float f6 = rect.bottom;
        qa5 n = n();
        ta5Var.getClass();
        float f7 = f6 - f4;
        if (f5 - f3 < 1.0f || f7 < 1.0f || f2 <= 0.0f) {
            return;
        }
        if (n.a()) {
            ta5Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
        }
        if (n.a > 0.05f) {
            int i3 = n.b;
            if ((i3 >>> 24) != 0) {
                ta5Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
            }
        }
        if (n.c > 0.05f) {
            int i4 = n.d;
            if ((i4 >>> 24) != 0) {
                ta5Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
            }
        }
        if (n.k > 0.05f) {
            int i5 = n.l;
            if ((i5 >>> 24) != 0) {
                ta5Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
            }
        }
    }

    @Override // t95
    public final boolean e() {
        c0g p = p();
        co0 co0Var = this.k0;
        return p != co0Var || co0Var == null || co0Var.c();
    }

    @Override // t95
    public final void f(int i) {
        co0 co0Var = this.k0;
        if (co0Var != null) {
            co0Var.f(i / 255.0f);
        }
    }

    @Override // t95
    public final void g(ua5 ua5Var) {
        this.e0 = true;
        updateColors();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        do0 do0Var = this.V;
        boolean e = do0Var.e();
        float[] fArr = do0Var.b;
        if (!e) {
            l(outline, do0Var.m, fArr);
        } else if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(do0Var.k);
        } else {
            RectF rectF = do0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        do0 do0Var = this.V;
        int i = do0Var.d;
        rect.set(i, i, i, i);
        return do0Var.e;
    }

    @Override // t95
    public final void h() {
        co0 co0Var = this.k0;
        if (co0Var != null) {
            co0Var.h = true;
        }
    }

    @Override // t95
    public final boolean j() {
        c0g p = p();
        co0 co0Var = this.k0;
        return p == co0Var && co0Var != null;
    }

    public final c0g k(va5 va5Var) {
        va5 w = w(va5Var);
        if (Color.alpha(this.y) == 255 || (w instanceof ab5)) {
            return this.h0;
        }
        if (w instanceof za5) {
            zn0 zn0Var = this.i0;
            if (zn0Var != null) {
                return zn0Var;
            }
            zn0 zn0Var2 = new zn0(this);
            this.i0 = zn0Var2;
            return zn0Var2;
        }
        ao0 ao0Var = this.j0;
        if (ao0Var != null) {
            return ao0Var;
        }
        ao0 ao0Var2 = new ao0(this);
        this.j0 = ao0Var2;
        return ao0Var2;
    }

    public final Path m() {
        return this.V.k;
    }

    public final qa5 n() {
        qa5 qa5Var;
        qa5 qa5Var2 = this.S;
        if (qa5Var2 != null) {
            return qa5Var2;
        }
        qa5 qa5Var3 = this.T;
        if (qa5Var3 != null) {
            return qa5Var3;
        }
        boolean z = this.U;
        do0 do0Var = this.V;
        if (z) {
            float f = do0Var.i;
            int i = this.H;
            qa5Var = new qa5(0.0f, 0, 0.0f, 0, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f, (f + do0Var.j) / 2.0f, fr2.f(0.5f, i, this.I));
        } else {
            qa5Var = new qa5(do0Var.i, this.H, do0Var.j, this.I, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f);
        }
        this.T = qa5Var;
        return qa5Var;
    }

    public final void o() {
        co0 co0Var = this.k0;
        if (co0Var != null) {
            co0Var.d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        do0 do0Var = this.V;
        do0Var.a.set(rect);
        do0Var.a();
        o();
    }

    public final c0g p() {
        c0g c0gVar;
        if (this.e0) {
            ua5 ua5Var = this.b;
            va5 va5Var = !ua5Var.a ? this.n : (this.b0 && ua5Var.b && Build.VERSION.SDK_INT >= 33) ? this.f : this.h;
            if (this.r != va5Var) {
                this.r = va5Var;
                co0 co0Var = this.k0;
                if (co0Var != null) {
                    co0Var.h = true;
                }
            }
        }
        va5 w = w(this.r);
        boolean z = Color.alpha(this.y) == 255;
        c0g c0gVar2 = this.d0;
        if (c0gVar2 != null && !this.e0 && this.f0 == w && this.g0 == z) {
            return c0gVar2;
        }
        this.e0 = false;
        this.f0 = w;
        this.g0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || !(this.r instanceof fo0) || (w instanceof ab5) || (w instanceof za5)) {
            c0gVar = k(w);
        } else {
            co0 co0Var2 = this.k0;
            c0gVar = co0Var2;
            if (co0Var2 == null) {
                co0 co0Var3 = new co0(this);
                co0Var3.g(this.s);
                co0Var3.f(this.c / 255.0f);
                co0Var3.d();
                this.k0 = co0Var3;
                c0gVar = co0Var3;
            }
        }
        co0 co0Var4 = this.k0;
        if (co0Var4 != null) {
            co0Var4.h(c0gVar == co0Var4 && this.b0 && this.b.b && i >= 33);
        }
        c0g c0gVar3 = this.d0;
        if (c0gVar3 != c0gVar && c0gVar3 != null) {
            c0gVar3.a();
        }
        this.d0 = c0gVar;
        return c0gVar;
    }

    public final void q(wn0 wn0Var) {
        this.w = wn0Var;
        if (this.M < 0.0f) {
            this.M = this.Y;
            this.N = this.Z;
        }
        updateColors();
        if (wn0Var instanceof jo0) {
            jo0 jo0Var = (jo0) wn0Var;
            float f = jo0Var.f;
            float f2 = jo0Var.h;
            do0 do0Var = this.V;
            do0Var.i = f;
            do0Var.j = f2;
            this.T = null;
            float c = jo0Var.c();
            float b = jo0Var.b();
            this.Y = c;
            this.Z = b;
        }
    }

    public final void r(int i) {
        do0 do0Var = this.V;
        if (do0Var.d != i) {
            do0Var.d = i;
            do0Var.a();
            o();
        }
    }

    public final void s(float f) {
        do0 do0Var = this.V;
        Arrays.fill(do0Var.b, f);
        Arrays.fill(do0Var.c, f);
        do0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        do0 do0Var = this.V;
        float[] fArr = do0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        do0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        do0 do0Var = this.V;
        float[] fArr = do0Var.b;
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
        float[] fArr2 = do0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        do0Var.a();
        o();
    }

    @Override // t95, ypd
    public final void updateColors() {
        this.Q = hrd.b;
        wn0 wn0Var = this.w;
        if (wn0Var != null) {
            if (wn0Var instanceof xn0) {
                ((xn0) wn0Var).d();
            }
            this.y = this.w.l();
            this.x = this.w.D1();
            this.H = this.w.l0();
            this.I = this.w.F0();
            this.J = this.w.o1();
            this.K = this.w.y0();
            this.L = this.w.n1();
            wn0 wn0Var2 = this.w;
            if (wn0Var2 instanceof jo0) {
                jo0 jo0Var = (jo0) wn0Var2;
                float c = jo0Var.c();
                float b = jo0Var.b();
                this.Y = c;
                this.Z = b;
            } else if (wn0Var2.J0() >= 0.0f) {
                float J0 = this.w.J0();
                float I0 = this.w.I0();
                this.Y = J0;
                this.Z = I0;
            } else {
                float f = this.M;
                if (f >= 0.0f) {
                    float f2 = this.N;
                    this.Y = f;
                    this.Z = f2;
                }
            }
            this.T = null;
            co0 co0Var = this.k0;
            if (co0Var != null) {
                co0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.V.f = i;
        o();
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
