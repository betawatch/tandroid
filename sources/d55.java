// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class d55 extends n45 {
    public e55 E;
    public e55 F;
    public e55 G;
    public u55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final p55 f;
    public final y45 h;
    public final j2f n;
    public final j2f r;
    public j2f s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public d55(p55 p55Var) {
        e55 e55Var = e55.b;
        this.E = e55Var;
        this.F = e55Var;
        this.G = e55Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = p55Var;
        this.h = p55Var instanceof y45 ? (y45) p55Var : null;
        char c = p55Var instanceof w55 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            j2f a55Var = i >= 29 ? new a55(this) : new z45(this, false);
            this.n = a55Var;
            this.r = a55Var;
        } else if (i >= 33) {
            this.n = new c55(this);
            this.r = new a55(this);
        } else if (i >= 31) {
            this.n = new b55(this);
            this.r = new a55(this);
        } else {
            this.n = new z45(this, true);
            this.r = new z45(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // n45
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
    
        if ((r0 instanceof z45) != false) goto L10;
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
            j2f j2fVar = this.s;
            j2fVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // n45
    public final boolean e() {
        return this.s.d();
    }

    @Override // n45
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // n45
    public final void g(o55 o55Var) {
        boolean z = o55Var.a;
        j2f j2fVar = this.r;
        j2f j2fVar2 = z ? this.n : j2fVar;
        j2f j2fVar3 = this.s;
        if (j2fVar3 != j2fVar2) {
            if (j2fVar3 != null) {
                j2fVar3.b();
            }
            this.s = j2fVar2;
            j2fVar2.e(this.c / 255.0f);
            if (this.s == j2fVar) {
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

    @Override // n45
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof z45);
    }

    public final LinearGradient l(e55 e55Var, float f, float f2, int i, int i2) {
        int i3 = e55Var == null ? -1 : e55Var.a;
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
        t75.a(t75.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // n45
    public final void updateColors() {
        u55 u55Var = this.H;
        if (u55Var != null) {
            this.I = p0c.p1(this.J / 255.0f, u55Var.b);
            this.K = p0c.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
