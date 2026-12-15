// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class r45 extends b45 {
    public s45 E;
    public s45 F;
    public s45 G;
    public i55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final d55 f;
    public final m45 h;
    public final gze n;
    public final gze r;
    public gze s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public r45(d55 d55Var) {
        s45 s45Var = s45.b;
        this.E = s45Var;
        this.F = s45Var;
        this.G = s45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = d55Var;
        this.h = d55Var instanceof m45 ? (m45) d55Var : null;
        char c = d55Var instanceof k55 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            gze o45Var = i >= 29 ? new o45(this) : new n45(this, false);
            this.n = o45Var;
            this.r = o45Var;
        } else if (i >= 33) {
            this.n = new q45(this);
            this.r = new o45(this);
        } else if (i >= 31) {
            this.n = new p45(this);
            this.r = new o45(this);
        } else {
            this.n = new n45(this, true);
            this.r = new n45(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // b45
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
    
        if ((r0 instanceof n45) != false) goto L10;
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
            gze gzeVar = this.s;
            gzeVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // b45
    public final boolean e() {
        return this.s.d();
    }

    @Override // b45
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // b45
    public final void g(c55 c55Var) {
        boolean z = c55Var.a;
        gze gzeVar = this.r;
        gze gzeVar2 = z ? this.n : gzeVar;
        gze gzeVar3 = this.s;
        if (gzeVar3 != gzeVar2) {
            if (gzeVar3 != null) {
                gzeVar3.b();
            }
            this.s = gzeVar2;
            gzeVar2.e(this.c / 255.0f);
            if (this.s == gzeVar) {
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

    @Override // b45
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof n45);
    }

    public final LinearGradient l(s45 s45Var, float f, float f2, int i, int i2) {
        int i3 = s45Var == null ? -1 : s45Var.a;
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
        i75.a(i75.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // b45
    public final void updateColors() {
        i55 i55Var = this.H;
        if (i55Var != null) {
            this.I = cyb.p1(this.J / 255.0f, i55Var.b);
            this.K = cyb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
