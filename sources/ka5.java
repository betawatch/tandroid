// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ka5 extends u95 {
    public la5 H;
    public la5 I;
    public la5 J;
    public bb5 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final wa5 f;
    public final fa5 h;
    public final uvg n;
    public final uvg r;
    public uvg s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public ka5(wa5 wa5Var) {
        la5 la5Var = la5.b;
        this.H = la5Var;
        this.I = la5Var;
        this.J = la5Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = wa5Var;
        this.h = wa5Var instanceof fa5 ? (fa5) wa5Var : null;
        char c = wa5Var instanceof db5 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            uvg ha5Var = i >= 29 ? new ha5(this) : new ga5(this, false);
            this.n = ha5Var;
            this.r = ha5Var;
        } else if (i >= 33) {
            this.n = new ja5(this);
            this.r = new ha5(this);
        } else if (i >= 31) {
            this.n = new ia5(this);
            this.r = new ha5(this);
        } else {
            this.n = new ga5(this, true);
            this.r = new ga5(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // u95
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
    
        if ((r0 instanceof ga5) != false) goto L10;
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
            uvg uvgVar = this.s;
            uvgVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // u95
    public final boolean e() {
        return this.s.d();
    }

    @Override // u95
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // u95
    public final void g(va5 va5Var) {
        boolean z = va5Var.a;
        uvg uvgVar = this.r;
        uvg uvgVar2 = z ? this.n : uvgVar;
        uvg uvgVar3 = this.s;
        if (uvgVar3 != uvgVar2) {
            if (uvgVar3 != null) {
                uvgVar3.b();
            }
            this.s = uvgVar2;
            uvgVar2.e(this.c / 255.0f);
            if (this.s == uvgVar) {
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

    @Override // u95
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof ga5);
    }

    public final LinearGradient l(la5 la5Var, float f, float f2, int i, int i2) {
        int i3 = la5Var == null ? -1 : la5Var.a;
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
        cd5.a(cd5.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // u95, hrd
    public final void updateColors() {
        bb5 bb5Var = this.K;
        if (bb5Var != null) {
            this.L = ord.q1(this.M / 255.0f, bb5Var.b);
            this.N = ord.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
