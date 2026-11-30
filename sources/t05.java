// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class t05 extends c05 {
    public u05 E;
    public u05 F;
    public u05 G;
    public g15 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final e15 f;
    public final o05 h;
    public final ise n;
    public final ise r;
    public ise s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public t05(e15 e15Var) {
        u05 u05Var = u05.b;
        this.E = u05Var;
        this.F = u05Var;
        this.G = u05Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = e15Var;
        this.h = e15Var instanceof o05 ? (o05) e15Var : null;
        char c = e15Var instanceof i15 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            ise q05Var = i >= 29 ? new q05(this) : new p05(this, false);
            this.n = q05Var;
            this.r = q05Var;
        } else if (i >= 33) {
            this.n = new s05(this);
            this.r = new q05(this);
        } else if (i >= 31) {
            this.n = new r05(this);
            this.r = new q05(this);
        } else {
            this.n = new p05(this, true);
            this.r = new p05(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // c05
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
    
        if ((r0 instanceof p05) != false) goto L10;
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
            ise iseVar = this.s;
            iseVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // c05
    public final boolean e() {
        return this.s.d();
    }

    @Override // c05
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // c05
    public final void g(d15 d15Var) {
        boolean z = d15Var.a;
        ise iseVar = this.r;
        ise iseVar2 = z ? this.n : iseVar;
        ise iseVar3 = this.s;
        if (iseVar3 != iseVar2) {
            if (iseVar3 != null) {
                iseVar3.b();
            }
            this.s = iseVar2;
            iseVar2.e(this.c / 255.0f);
            if (this.s == iseVar) {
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

    @Override // c05
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof p05);
    }

    public final LinearGradient l(u05 u05Var, float f, float f2, int i, int i2) {
        int i3 = u05Var == null ? -1 : u05Var.a;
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

    @Override // c05, qrb
    public final void updateColors() {
        g15 g15Var = this.H;
        if (g15Var != null) {
            this.I = xrb.p1(this.J / 255.0f, g15Var.b);
            this.K = xrb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
