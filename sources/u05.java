// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class u05 extends d05 {
    public v05 E;
    public v05 F;
    public v05 G;
    public h15 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final f15 f;
    public final p05 h;
    public final bre n;
    public final bre r;
    public bre s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public u05(f15 f15Var) {
        v05 v05Var = v05.b;
        this.E = v05Var;
        this.F = v05Var;
        this.G = v05Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = f15Var;
        this.h = f15Var instanceof p05 ? (p05) f15Var : null;
        char c = f15Var instanceof j15 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            bre r05Var = i >= 29 ? new r05(this) : new q05(this, false);
            this.n = r05Var;
            this.r = r05Var;
        } else if (i >= 33) {
            this.n = new t05(this);
            this.r = new r05(this);
        } else if (i >= 31) {
            this.n = new s05(this);
            this.r = new r05(this);
        } else {
            this.n = new q05(this, true);
            this.r = new q05(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // d05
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
    
        if ((r0 instanceof q05) != false) goto L10;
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
            bre breVar = this.s;
            breVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // d05
    public final boolean e() {
        return this.s.d();
    }

    @Override // d05
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // d05
    public final void g(e15 e15Var) {
        boolean z = e15Var.a;
        bre breVar = this.r;
        bre breVar2 = z ? this.n : breVar;
        bre breVar3 = this.s;
        if (breVar3 != breVar2) {
            if (breVar3 != null) {
                breVar3.b();
            }
            this.s = breVar2;
            breVar2.e(this.c / 255.0f);
            if (this.s == breVar) {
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

    @Override // d05
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof q05);
    }

    public final LinearGradient l(v05 v05Var, float f, float f2, int i, int i2) {
        int i3 = v05Var == null ? -1 : v05Var.a;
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
        f35.a(f35.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // d05, tqb
    public final void updateColors() {
        h15 h15Var = this.H;
        if (h15Var != null) {
            this.I = brb.p1(this.J / 255.0f, h15Var.b);
            this.K = brb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
