// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class k25 extends t15 {
    public l25 E;
    public l25 F;
    public l25 G;
    public y25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final w25 f;
    public final f25 h;
    public final pue n;
    public final pue r;
    public pue s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public k25(w25 w25Var) {
        l25 l25Var = l25.b;
        this.E = l25Var;
        this.F = l25Var;
        this.G = l25Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = w25Var;
        this.h = w25Var instanceof f25 ? (f25) w25Var : null;
        char c = w25Var instanceof a35 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            pue h25Var = i >= 29 ? new h25(this) : new g25(this, false);
            this.n = h25Var;
            this.r = h25Var;
        } else if (i >= 33) {
            this.n = new j25(this);
            this.r = new h25(this);
        } else if (i >= 31) {
            this.n = new i25(this);
            this.r = new h25(this);
        } else {
            this.n = new g25(this, true);
            this.r = new g25(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // t15
    public final void a() {
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            this.s.b();
            return;
        }
        RectF rectF = this.M;
        rectF.set(bounds);
        rectF.offset(this.d, this.e);
        this.s.a(bounds, rectF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x002a, code lost:
    
        if ((r0 instanceof g25) != false) goto L10;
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
            pue pueVar = this.s;
            pueVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // t15
    public final boolean e() {
        return this.s.d();
    }

    @Override // t15
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // t15
    public final void g(v25 v25Var) {
        boolean z = v25Var.a;
        pue pueVar = this.r;
        pue pueVar2 = z ? this.n : pueVar;
        pue pueVar3 = this.s;
        if (pueVar3 != pueVar2) {
            if (pueVar3 != null) {
                pueVar3.b();
            }
            this.s = pueVar2;
            pueVar2.e(this.c / 255.0f);
            if (this.s == pueVar) {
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

    @Override // t15
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof g25);
    }

    public final LinearGradient l(l25 l25Var, float f, float f2, int i, int i2) {
        int i3 = l25Var == null ? -1 : l25Var.a;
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
        x45.a(x45.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // t15, ptb
    public final void updateColors() {
        y25 y25Var = this.H;
        if (y25Var != null) {
            this.I = xtb.p1(this.J / 255.0f, y25Var.b);
            this.K = xtb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
