// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class t15 extends d15 {
    public u15 H;
    public u15 I;
    public u15 J;
    public k25 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final f25 f;
    public final o15 h;
    public final oyh n;
    public final oyh r;
    public oyh s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public t15(f25 f25Var) {
        u15 u15Var = u15.b;
        this.H = u15Var;
        this.I = u15Var;
        this.J = u15Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = f25Var;
        this.h = f25Var instanceof o15 ? (o15) f25Var : null;
        char c = f25Var instanceof m25 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            oyh q15Var = i >= 29 ? new q15(this) : new p15(this, false);
            this.n = q15Var;
            this.r = q15Var;
        } else if (i >= 33) {
            this.n = new s15(this);
            this.r = new q15(this);
        } else if (i >= 31) {
            this.n = new r15(this);
            this.r = new q15(this);
        } else {
            this.n = new p15(this, true);
            this.r = new p15(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // d15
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
    
        if ((r0 instanceof p15) != false) goto L10;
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
            oyh oyhVar = this.s;
            oyhVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // d15
    public final boolean e() {
        return this.s.d();
    }

    @Override // d15
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // d15
    public final void g(e25 e25Var) {
        boolean z = e25Var.a;
        oyh oyhVar = this.r;
        oyh oyhVar2 = z ? this.n : oyhVar;
        oyh oyhVar3 = this.s;
        if (oyhVar3 != oyhVar2) {
            if (oyhVar3 != null) {
                oyhVar3.b();
            }
            this.s = oyhVar2;
            oyhVar2.e(this.c / 255.0f);
            if (this.s == oyhVar) {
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

    @Override // d15
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof p15);
    }

    public final LinearGradient l(u15 u15Var, float f, float f2, int i, int i2) {
        int i3 = u15Var == null ? -1 : u15Var.a;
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
        j45.a(j45.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // d15
    public final void updateColors() {
        k25 k25Var = this.K;
        if (k25Var != null) {
            this.L = eve.q1(this.M / 255.0f, k25Var.b);
            this.N = eve.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
