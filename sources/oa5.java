// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class oa5 extends y95 {
    public pa5 H;
    public pa5 I;
    public pa5 J;
    public fb5 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final ab5 f;
    public final ja5 h;
    public final fbf n;
    public final fbf r;
    public fbf s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public oa5(ab5 ab5Var) {
        pa5 pa5Var = pa5.b;
        this.H = pa5Var;
        this.I = pa5Var;
        this.J = pa5Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = ab5Var;
        this.h = ab5Var instanceof ja5 ? (ja5) ab5Var : null;
        char c = ab5Var instanceof hb5 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            fbf la5Var = i >= 29 ? new la5(this) : new ka5(this, false);
            this.n = la5Var;
            this.r = la5Var;
        } else if (i >= 33) {
            this.n = new na5(this);
            this.r = new la5(this);
        } else if (i >= 31) {
            this.n = new ma5(this);
            this.r = new la5(this);
        } else {
            this.n = new ka5(this, true);
            this.r = new ka5(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // y95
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
    
        if ((r0 instanceof ka5) != false) goto L10;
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
            fbf fbfVar = this.s;
            fbfVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // y95
    public final boolean e() {
        return this.s.d();
    }

    @Override // y95
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // y95
    public final void g(za5 za5Var) {
        boolean z = za5Var.a;
        fbf fbfVar = this.r;
        fbf fbfVar2 = z ? this.n : fbfVar;
        fbf fbfVar3 = this.s;
        if (fbfVar3 != fbfVar2) {
            if (fbfVar3 != null) {
                fbfVar3.b();
            }
            this.s = fbfVar2;
            fbfVar2.e(this.c / 255.0f);
            if (this.s == fbfVar) {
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

    @Override // y95
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof ka5);
    }

    public final LinearGradient l(pa5 pa5Var, float f, float f2, int i, int i2) {
        int i3 = pa5Var == null ? -1 : pa5Var.a;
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
        fd5.a(fd5.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // y95, w6c
    public final void updateColors() {
        fb5 fb5Var = this.K;
        if (fb5Var != null) {
            this.L = d7c.q1(this.M / 255.0f, fb5Var.b);
            this.N = d7c.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
