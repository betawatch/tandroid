// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ja5 extends t95 {
    public ka5 H;
    public ka5 I;
    public ka5 J;
    public ab5 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final va5 f;
    public final ea5 h;
    public final jug n;
    public final jug r;
    public jug s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public ja5(va5 va5Var) {
        ka5 ka5Var = ka5.b;
        this.H = ka5Var;
        this.I = ka5Var;
        this.J = ka5Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = va5Var;
        this.h = va5Var instanceof ea5 ? (ea5) va5Var : null;
        char c = va5Var instanceof cb5 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            jug ga5Var = i >= 29 ? new ga5(this) : new fa5(this, false);
            this.n = ga5Var;
            this.r = ga5Var;
        } else if (i >= 33) {
            this.n = new ia5(this);
            this.r = new ga5(this);
        } else if (i >= 31) {
            this.n = new ha5(this);
            this.r = new ga5(this);
        } else {
            this.n = new fa5(this, true);
            this.r = new fa5(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // t95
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
    
        if ((r0 instanceof fa5) != false) goto L10;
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
            jug jugVar = this.s;
            jugVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // t95
    public final boolean e() {
        return this.s.d();
    }

    @Override // t95
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // t95
    public final void g(ua5 ua5Var) {
        boolean z = ua5Var.a;
        jug jugVar = this.r;
        jug jugVar2 = z ? this.n : jugVar;
        jug jugVar3 = this.s;
        if (jugVar3 != jugVar2) {
            if (jugVar3 != null) {
                jugVar3.b();
            }
            this.s = jugVar2;
            jugVar2.e(this.c / 255.0f);
            if (this.s == jugVar) {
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

    @Override // t95
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof fa5);
    }

    public final LinearGradient l(ka5 ka5Var, float f, float f2, int i, int i2) {
        int i3 = ka5Var == null ? -1 : ka5Var.a;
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
        bd5.a(bd5.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // t95, ypd
    public final void updateColors() {
        ab5 ab5Var = this.K;
        if (ab5Var != null) {
            this.L = fqd.q1(this.M / 255.0f, ab5Var.b);
            this.N = fqd.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
