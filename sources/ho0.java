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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ho0 extends y95 implements w6c {
    private static Path l0 = new Path();
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public float N;
    public int O;
    public int P;
    public va5 S;
    public va5 T;
    public boolean U;
    public final go0 V;
    public bo0 W;
    public boolean X;
    public float Y;
    public float Z;
    public float a0;
    public boolean b0;
    public int c0;
    public wge d0;
    public boolean e0;
    public final ab5 f;
    public ab5 f0;
    public boolean g0;
    public final ab5 h;
    public final eo0 h0;
    public co0 i0;
    public do0 j0;
    public fo0 k0;
    public final ab5 n;
    public ab5 r;
    public zn0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float M = -1.0f;
    public int Q = f8c.b;
    public final ya5 R = new ya5();

    public ho0(ab5 ab5Var, ab5 ab5Var2, ab5 ab5Var3) {
        go0 go0Var = new go0();
        this.V = go0Var;
        this.a0 = 1.0f;
        this.c0 = ia5.I;
        this.e0 = true;
        this.h0 = new eo0(this);
        this.f = ab5Var;
        this.h = ab5Var2;
        this.n = ab5Var3;
        za5 za5Var = this.b;
        if (!za5Var.a) {
            ab5Var = ab5Var3;
        } else if (!this.b0 || !za5Var.b || Build.VERSION.SDK_INT < 33) {
            ab5Var = ab5Var2;
        }
        this.r = ab5Var;
        go0Var.i = cn.O(1.0f);
        go0Var.j = cn.O(0.6666667f);
        this.Y = cn.O(1.0f);
        this.Z = cn.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (rkf.a(fArr)) {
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

    public static ab5 w(ab5 ab5Var) {
        while (ab5Var instanceof kb5) {
            ab5Var = ((kb5) ab5Var).a;
        }
        return ab5Var;
    }

    @Override // y95
    public final void a() {
        wge p = p();
        fo0 fo0Var = this.k0;
        if (p != fo0Var || fo0Var == null) {
            return;
        }
        fo0Var.e();
    }

    @Override // y95
    public final void b(Rect rect) {
        rect.set(this.V.m);
    }

    @Override // y95
    public final int c() {
        return this.O;
    }

    @Override // y95
    public final int d() {
        return this.P;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        ab5 ab5Var;
        int i = f8c.b;
        if (this.Q != i) {
            this.Q = i;
            try {
                updateColors();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
        int i2 = ia5.I;
        if (this.c0 != i2) {
            this.c0 = i2;
            za5 f = ia5.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        go0 go0Var = this.V;
        if (go0Var.m.isEmpty()) {
            return;
        }
        wge p = p();
        ab5 ab5Var2 = this.r;
        if (p == this.k0 && !canvas.isHardwareAccelerated()) {
            ab5 w = w(w(this.r));
            if (Build.VERSION.SDK_INT >= 29 && (w instanceof jb5) && (ab5Var = ((jb5) w).a) != null) {
                w = w(ab5Var);
            }
            ab5Var2 = w;
            p = k(ab5Var2);
        }
        p.b(canvas, ab5Var2);
        float f2 = this.c / 255.0f;
        Rect rect = go0Var.m;
        boolean e2 = go0Var.e();
        ya5 ya5Var = this.R;
        if (!e2) {
            ya5Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, go0Var.b, n(), f2);
            return;
        }
        Path path = go0Var.k;
        long j = go0Var.x;
        float f3 = rect.left;
        float f4 = rect.top;
        float f5 = rect.right;
        float f6 = rect.bottom;
        va5 n = n();
        ya5Var.getClass();
        float f7 = f6 - f4;
        if (f5 - f3 < 1.0f || f7 < 1.0f || f2 <= 0.0f) {
            return;
        }
        if (n.a()) {
            ya5Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
        }
        if (n.a > 0.05f) {
            int i3 = n.b;
            if ((i3 >>> 24) != 0) {
                ya5Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
            }
        }
        if (n.c > 0.05f) {
            int i4 = n.d;
            if ((i4 >>> 24) != 0) {
                ya5Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
            }
        }
        if (n.k > 0.05f) {
            int i5 = n.l;
            if ((i5 >>> 24) != 0) {
                ya5Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
            }
        }
    }

    @Override // y95
    public final boolean e() {
        wge p = p();
        fo0 fo0Var = this.k0;
        return p != fo0Var || fo0Var == null || fo0Var.c();
    }

    @Override // y95
    public final void f(int i) {
        fo0 fo0Var = this.k0;
        if (fo0Var != null) {
            fo0Var.f(i / 255.0f);
        }
    }

    @Override // y95
    public final void g(za5 za5Var) {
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
        go0 go0Var = this.V;
        boolean e = go0Var.e();
        float[] fArr = go0Var.b;
        if (!e) {
            l(outline, go0Var.m, fArr);
        } else if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(go0Var.k);
        } else {
            RectF rectF = go0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        go0 go0Var = this.V;
        int i = go0Var.d;
        rect.set(i, i, i, i);
        return go0Var.e;
    }

    @Override // y95
    public final void h() {
        fo0 fo0Var = this.k0;
        if (fo0Var != null) {
            fo0Var.h = true;
        }
    }

    @Override // y95
    public final boolean j() {
        wge p = p();
        fo0 fo0Var = this.k0;
        return p == fo0Var && fo0Var != null;
    }

    public final wge k(ab5 ab5Var) {
        ab5 w = w(ab5Var);
        if (Color.alpha(this.y) == 255 || (w instanceof fb5)) {
            return this.h0;
        }
        if (w instanceof eb5) {
            co0 co0Var = this.i0;
            if (co0Var != null) {
                return co0Var;
            }
            co0 co0Var2 = new co0(this);
            this.i0 = co0Var2;
            return co0Var2;
        }
        do0 do0Var = this.j0;
        if (do0Var != null) {
            return do0Var;
        }
        do0 do0Var2 = new do0(this);
        this.j0 = do0Var2;
        return do0Var2;
    }

    public final Path m() {
        return this.V.k;
    }

    public final va5 n() {
        va5 va5Var;
        va5 va5Var2 = this.S;
        if (va5Var2 != null) {
            return va5Var2;
        }
        va5 va5Var3 = this.T;
        if (va5Var3 != null) {
            return va5Var3;
        }
        boolean z = this.U;
        go0 go0Var = this.V;
        if (z) {
            float f = go0Var.i;
            int i = this.H;
            va5Var = new va5(0.0f, 0, 0.0f, 0, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f, (f + go0Var.j) / 2.0f, mr2.f(0.5f, i, this.I));
        } else {
            va5Var = new va5(go0Var.i, this.H, go0Var.j, this.I, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f);
        }
        this.T = va5Var;
        return va5Var;
    }

    public final void o() {
        fo0 fo0Var = this.k0;
        if (fo0Var != null) {
            fo0Var.d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        go0 go0Var = this.V;
        go0Var.a.set(rect);
        go0Var.a();
        o();
    }

    public final wge p() {
        wge wgeVar;
        if (this.e0) {
            za5 za5Var = this.b;
            ab5 ab5Var = !za5Var.a ? this.n : (this.b0 && za5Var.b && Build.VERSION.SDK_INT >= 33) ? this.f : this.h;
            if (this.r != ab5Var) {
                this.r = ab5Var;
                fo0 fo0Var = this.k0;
                if (fo0Var != null) {
                    fo0Var.h = true;
                }
            }
        }
        ab5 w = w(this.r);
        boolean z = Color.alpha(this.y) == 255;
        wge wgeVar2 = this.d0;
        if (wgeVar2 != null && !this.e0 && this.f0 == w && this.g0 == z) {
            return wgeVar2;
        }
        this.e0 = false;
        this.f0 = w;
        this.g0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || !(this.r instanceof io0) || (w instanceof fb5) || (w instanceof eb5)) {
            wgeVar = k(w);
        } else {
            fo0 fo0Var2 = this.k0;
            wgeVar = fo0Var2;
            if (fo0Var2 == null) {
                fo0 fo0Var3 = new fo0(this);
                fo0Var3.g(this.s);
                fo0Var3.f(this.c / 255.0f);
                fo0Var3.d();
                this.k0 = fo0Var3;
                wgeVar = fo0Var3;
            }
        }
        fo0 fo0Var4 = this.k0;
        if (fo0Var4 != null) {
            fo0Var4.h(wgeVar == fo0Var4 && this.b0 && this.b.b && i >= 33);
        }
        wge wgeVar3 = this.d0;
        if (wgeVar3 != wgeVar && wgeVar3 != null) {
            wgeVar3.a();
        }
        this.d0 = wgeVar;
        return wgeVar;
    }

    public final void q(zn0 zn0Var) {
        this.w = zn0Var;
        if (this.M < 0.0f) {
            this.M = this.Y;
            this.N = this.Z;
        }
        updateColors();
        if (zn0Var instanceof mo0) {
            mo0 mo0Var = (mo0) zn0Var;
            float f = mo0Var.f;
            float f2 = mo0Var.h;
            go0 go0Var = this.V;
            go0Var.i = f;
            go0Var.j = f2;
            this.T = null;
            float c = mo0Var.c();
            float b = mo0Var.b();
            this.Y = c;
            this.Z = b;
        }
    }

    public final void r(int i) {
        go0 go0Var = this.V;
        if (go0Var.d != i) {
            go0Var.d = i;
            go0Var.a();
            o();
        }
    }

    public final void s(float f) {
        go0 go0Var = this.V;
        Arrays.fill(go0Var.b, f);
        Arrays.fill(go0Var.c, f);
        go0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        go0 go0Var = this.V;
        float[] fArr = go0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        go0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        go0 go0Var = this.V;
        float[] fArr = go0Var.b;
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
        float[] fArr2 = go0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        go0Var.a();
        o();
    }

    @Override // y95, w6c
    public final void updateColors() {
        this.Q = f8c.b;
        zn0 zn0Var = this.w;
        if (zn0Var != null) {
            if (zn0Var instanceof ao0) {
                ((ao0) zn0Var).d();
            }
            this.y = this.w.i();
            this.x = this.w.A1();
            this.H = this.w.j0();
            this.I = this.w.E0();
            this.J = this.w.l1();
            this.K = this.w.x0();
            this.L = this.w.k1();
            zn0 zn0Var2 = this.w;
            if (zn0Var2 instanceof mo0) {
                mo0 mo0Var = (mo0) zn0Var2;
                float c = mo0Var.c();
                float b = mo0Var.b();
                this.Y = c;
                this.Z = b;
            } else if (zn0Var2.J0() >= 0.0f) {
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
            fo0 fo0Var = this.k0;
            if (fo0Var != null) {
                fo0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.V.f = i;
        o();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
