// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class p45 extends z35 {
    public q45 E;
    public q45 F;
    public q45 G;
    public g55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final b55 f;
    public final k45 h;
    public final wye n;
    public final wye r;
    public wye s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public p45(b55 b55Var) {
        q45 q45Var = q45.b;
        this.E = q45Var;
        this.F = q45Var;
        this.G = q45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = b55Var;
        this.h = b55Var instanceof k45 ? (k45) b55Var : null;
        char c = b55Var instanceof i55 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            wye m45Var = i >= 29 ? new m45(this) : new l45(this, false);
            this.n = m45Var;
            this.r = m45Var;
        } else if (i >= 33) {
            this.n = new o45(this);
            this.r = new m45(this);
        } else if (i >= 31) {
            this.n = new n45(this);
            this.r = new m45(this);
        } else {
            this.n = new l45(this, true);
            this.r = new l45(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // z35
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
    
        if ((r0 instanceof l45) != false) goto L10;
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
            wye wyeVar = this.s;
            wyeVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // z35
    public final boolean e() {
        return this.s.d();
    }

    @Override // z35
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // z35
    public final void g(a55 a55Var) {
        boolean z = a55Var.a;
        wye wyeVar = this.r;
        wye wyeVar2 = z ? this.n : wyeVar;
        wye wyeVar3 = this.s;
        if (wyeVar3 != wyeVar2) {
            if (wyeVar3 != null) {
                wyeVar3.b();
            }
            this.s = wyeVar2;
            wyeVar2.e(this.c / 255.0f);
            if (this.s == wyeVar) {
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

    @Override // z35
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof l45);
    }

    public final LinearGradient l(q45 q45Var, float f, float f2, int i, int i2) {
        int i3 = q45Var == null ? -1 : q45Var.a;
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
        g75.a(g75.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // z35
    public final void updateColors() {
        g55 g55Var = this.H;
        if (g55Var != null) {
            this.I = vxb.p1(this.J / 255.0f, g55Var.b);
            this.K = vxb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
