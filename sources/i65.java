// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class i65 extends s55 {
    public j65 H;
    public j65 I;
    public j65 J;
    public z65 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final u65 f;
    public final d65 h;
    public final tmh n;
    public final tmh r;
    public tmh s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public i65(u65 u65Var) {
        j65 j65Var = j65.b;
        this.H = j65Var;
        this.I = j65Var;
        this.J = j65Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = u65Var;
        this.h = u65Var instanceof d65 ? (d65) u65Var : null;
        char c = u65Var instanceof b75 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            tmh f65Var = i >= 29 ? new f65(this) : new e65(this, false);
            this.n = f65Var;
            this.r = f65Var;
        } else if (i >= 33) {
            this.n = new h65(this);
            this.r = new f65(this);
        } else if (i >= 31) {
            this.n = new g65(this);
            this.r = new f65(this);
        } else {
            this.n = new e65(this, true);
            this.r = new e65(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // s55
    public final void a() {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            this.s.b();
            return;
        }
        RectF rectF = this.P;
        rectF.set(bounds);
        rectF.offset(this.d, this.e);
        this.s.a(bounds, rectF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if ((r0 instanceof e65) != false) goto L10;
     */
    @Override // android.graphics.drawable.Drawable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        if (bounds.isEmpty() || this.c <= 0) {
            return;
        }
        canvas.save();
        canvas.clipRect(bounds);
        canvas.translate(bounds.left, bounds.top);
        if (!canvas.isHardwareAccelerated()) {
            tmh tmhVar = this.s;
            tmhVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // s55
    public final boolean e() {
        return this.s.d();
    }

    @Override // s55
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // s55
    public final void g(t65 t65Var) {
        boolean z = t65Var.a;
        tmh tmhVar = this.r;
        tmh tmhVar2 = z ? this.n : tmhVar;
        tmh tmhVar3 = this.s;
        if (tmhVar3 != tmhVar2) {
            if (tmhVar3 != null) {
                tmhVar3.b();
            }
            this.s = tmhVar2;
            tmhVar2.e(this.c / 255.0f);
            if (this.s == tmhVar) {
                this.x = true;
            } else {
                this.w = true;
            }
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // s55
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof e65);
    }

    public final LinearGradient l(j65 j65Var, float f, float f2, int i, int i2) {
        int i3 = j65Var == null ? -1 : j65Var.a;
        float f3 = 0.0f;
        float f4 = f - 0.0f;
        float max = Math.max(0.0f, f4 - f2);
        if (i3 != -1) {
            max = Math.min(i3, max);
        }
        float f5 = 1.0f / i2;
        int i4 = this.y;
        boolean z = i4 == 1 || i4 == 2;
        if (z) {
            f3 = -0.0f;
        } else {
            f4 = 0.0f;
        }
        float f6 = (f4 + f3) * f5;
        float max2 = (Math.max(max * f5, 0.001f) * (z ? -1.0f : 1.0f)) + f6;
        int[] iArr = new int[8];
        z85.a(z85.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // s55
    public final void updateColors() {
        z65 z65Var = this.K;
        if (z65Var != null) {
            this.L = aje.q1(this.M / 255.0f, z65Var.b);
            this.N = aje.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
