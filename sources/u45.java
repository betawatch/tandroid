// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class u45 extends e45 {
    public v45 E;
    public v45 F;
    public v45 G;
    public l55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final g55 f;
    public final p45 h;
    public final kze n;
    public final kze r;
    public kze s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public u45(g55 g55Var) {
        v45 v45Var = v45.b;
        this.E = v45Var;
        this.F = v45Var;
        this.G = v45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = g55Var;
        this.h = g55Var instanceof p45 ? (p45) g55Var : null;
        char c = g55Var instanceof n55 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            kze r45Var = i >= 29 ? new r45(this) : new q45(this, false);
            this.n = r45Var;
            this.r = r45Var;
        } else if (i >= 33) {
            this.n = new t45(this);
            this.r = new r45(this);
        } else if (i >= 31) {
            this.n = new s45(this);
            this.r = new r45(this);
        } else {
            this.n = new q45(this, true);
            this.r = new q45(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // e45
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
    
        if ((r0 instanceof q45) != false) goto L10;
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
            kze kzeVar = this.s;
            kzeVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // e45
    public final boolean e() {
        return this.s.d();
    }

    @Override // e45
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // e45
    public final void g(f55 f55Var) {
        boolean z = f55Var.a;
        kze kzeVar = this.r;
        kze kzeVar2 = z ? this.n : kzeVar;
        kze kzeVar3 = this.s;
        if (kzeVar3 != kzeVar2) {
            if (kzeVar3 != null) {
                kzeVar3.b();
            }
            this.s = kzeVar2;
            kzeVar2.e(this.c / 255.0f);
            if (this.s == kzeVar) {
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

    @Override // e45
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof q45);
    }

    public final LinearGradient l(v45 v45Var, float f, float f2, int i, int i2) {
        int i3 = v45Var == null ? -1 : v45Var.a;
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
        l75.a(l75.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // e45, zxb
    public final void updateColors() {
        l55 l55Var = this.H;
        if (l55Var != null) {
            this.I = gyb.p1(this.J / 255.0f, l55Var.b);
            this.K = gyb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
