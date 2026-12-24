// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qa5 extends aa5 {
    public ra5 H;
    public ra5 I;
    public ra5 J;
    public hb5 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final cb5 f;
    public final la5 h;
    public final ncf n;
    public final ncf r;
    public ncf s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public qa5(cb5 cb5Var) {
        ra5 ra5Var = ra5.b;
        this.H = ra5Var;
        this.I = ra5Var;
        this.J = ra5Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = cb5Var;
        this.h = cb5Var instanceof la5 ? (la5) cb5Var : null;
        char c = cb5Var instanceof jb5 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            ncf na5Var = i >= 29 ? new na5(this) : new ma5(this, false);
            this.n = na5Var;
            this.r = na5Var;
        } else if (i >= 33) {
            this.n = new pa5(this);
            this.r = new na5(this);
        } else if (i >= 31) {
            this.n = new oa5(this);
            this.r = new na5(this);
        } else {
            this.n = new ma5(this, true);
            this.r = new ma5(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // aa5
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
    
        if ((r0 instanceof ma5) != false) goto L10;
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
            ncf ncfVar = this.s;
            ncfVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // aa5
    public final boolean e() {
        return this.s.d();
    }

    @Override // aa5
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // aa5
    public final void g(bb5 bb5Var) {
        boolean z = bb5Var.a;
        ncf ncfVar = this.r;
        ncf ncfVar2 = z ? this.n : ncfVar;
        ncf ncfVar3 = this.s;
        if (ncfVar3 != ncfVar2) {
            if (ncfVar3 != null) {
                ncfVar3.b();
            }
            this.s = ncfVar2;
            ncfVar2.e(this.c / 255.0f);
            if (this.s == ncfVar) {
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

    @Override // aa5
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof ma5);
    }

    public final LinearGradient l(ra5 ra5Var, float f, float f2, int i, int i2) {
        int i3 = ra5Var == null ? -1 : ra5Var.a;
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
        id5.a(id5.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // aa5, e8c
    public final void updateColors() {
        hb5 hb5Var = this.K;
        if (hb5Var != null) {
            this.L = l8c.q1(this.M / 255.0f, hb5Var.b);
            this.N = l8c.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
