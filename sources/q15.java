// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class q15 extends z05 {
    public r15 E;
    public r15 F;
    public r15 G;
    public e25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final c25 f;
    public final l15 h;
    public final pte n;
    public final pte r;
    public pte s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public q15(c25 c25Var) {
        r15 r15Var = r15.b;
        this.E = r15Var;
        this.F = r15Var;
        this.G = r15Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = c25Var;
        this.h = c25Var instanceof l15 ? (l15) c25Var : null;
        char c = c25Var instanceof g25 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            pte n15Var = i >= 29 ? new n15(this) : new m15(this, false);
            this.n = n15Var;
            this.r = n15Var;
        } else if (i >= 33) {
            this.n = new p15(this);
            this.r = new n15(this);
        } else if (i >= 31) {
            this.n = new o15(this);
            this.r = new n15(this);
        } else {
            this.n = new m15(this, true);
            this.r = new m15(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // z05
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
    
        if ((r0 instanceof m15) != false) goto L10;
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
            pte pteVar = this.s;
            pteVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // z05
    public final boolean e() {
        return this.s.d();
    }

    @Override // z05
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // z05
    public final void g(b25 b25Var) {
        boolean z = b25Var.a;
        pte pteVar = this.r;
        pte pteVar2 = z ? this.n : pteVar;
        pte pteVar3 = this.s;
        if (pteVar3 != pteVar2) {
            if (pteVar3 != null) {
                pteVar3.b();
            }
            this.s = pteVar2;
            pteVar2.e(this.c / 255.0f);
            if (this.s == pteVar) {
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

    @Override // z05
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof m15);
    }

    public final LinearGradient l(r15 r15Var, float f, float f2, int i, int i2) {
        int i3 = r15Var == null ? -1 : r15Var.a;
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
        d45.a(d45.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // z05
    public final void updateColors() {
        e25 e25Var = this.H;
        if (e25Var != null) {
            this.I = ctb.p1(this.J / 255.0f, e25Var.b);
            this.K = ctb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
