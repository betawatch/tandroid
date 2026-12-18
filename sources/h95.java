// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class h95 extends r85 {
    public i95 H;
    public i95 I;
    public i95 J;
    public y95 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final t95 f;
    public final c95 h;
    public final aaf n;
    public final aaf r;
    public aaf s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public h95(t95 t95Var) {
        i95 i95Var = i95.b;
        this.H = i95Var;
        this.I = i95Var;
        this.J = i95Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = t95Var;
        this.h = t95Var instanceof c95 ? (c95) t95Var : null;
        char c = t95Var instanceof aa5 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            aaf e95Var = i >= 29 ? new e95(this) : new d95(this, false);
            this.n = e95Var;
            this.r = e95Var;
        } else if (i >= 33) {
            this.n = new g95(this);
            this.r = new e95(this);
        } else if (i >= 31) {
            this.n = new f95(this);
            this.r = new e95(this);
        } else {
            this.n = new d95(this, true);
            this.r = new d95(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // r85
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
    
        if ((r0 instanceof d95) != false) goto L10;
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
            aaf aafVar = this.s;
            aafVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // r85
    public final boolean e() {
        return this.s.d();
    }

    @Override // r85
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // r85
    public final void g(s95 s95Var) {
        boolean z = s95Var.a;
        aaf aafVar = this.r;
        aaf aafVar2 = z ? this.n : aafVar;
        aaf aafVar3 = this.s;
        if (aafVar3 != aafVar2) {
            if (aafVar3 != null) {
                aafVar3.b();
            }
            this.s = aafVar2;
            aafVar2.e(this.c / 255.0f);
            if (this.s == aafVar) {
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

    @Override // r85
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof d95);
    }

    public final LinearGradient l(i95 i95Var, float f, float f2, int i, int i2) {
        int i3 = i95Var == null ? -1 : i95Var.a;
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
        zb5.a(zb5.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // r85
    public final void updateColors() {
        y95 y95Var = this.K;
        if (y95Var != null) {
            this.L = j6c.p1(this.M / 255.0f, y95Var.b);
            this.N = j6c.p1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
