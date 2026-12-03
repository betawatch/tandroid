// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class j25 extends s15 {
    public k25 E;
    public k25 F;
    public k25 G;
    public x25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final v25 f;
    public final e25 h;
    public final oue n;
    public final oue r;
    public oue s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public j25(v25 v25Var) {
        k25 k25Var = k25.b;
        this.E = k25Var;
        this.F = k25Var;
        this.G = k25Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = v25Var;
        this.h = v25Var instanceof e25 ? (e25) v25Var : null;
        char c = v25Var instanceof z25 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            oue g25Var = i >= 29 ? new g25(this) : new f25(this, false);
            this.n = g25Var;
            this.r = g25Var;
        } else if (i >= 33) {
            this.n = new i25(this);
            this.r = new g25(this);
        } else if (i >= 31) {
            this.n = new h25(this);
            this.r = new g25(this);
        } else {
            this.n = new f25(this, true);
            this.r = new f25(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // s15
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
    
        if ((r0 instanceof f25) != false) goto L10;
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
            oue oueVar = this.s;
            oueVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // s15
    public final boolean e() {
        return this.s.d();
    }

    @Override // s15
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // s15
    public final void g(u25 u25Var) {
        boolean z = u25Var.a;
        oue oueVar = this.r;
        oue oueVar2 = z ? this.n : oueVar;
        oue oueVar3 = this.s;
        if (oueVar3 != oueVar2) {
            if (oueVar3 != null) {
                oueVar3.b();
            }
            this.s = oueVar2;
            oueVar2.e(this.c / 255.0f);
            if (this.s == oueVar) {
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

    @Override // s15
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof f25);
    }

    public final LinearGradient l(k25 k25Var, float f, float f2, int i, int i2) {
        int i3 = k25Var == null ? -1 : k25Var.a;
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
        w45.a(w45.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // s15, otb
    public final void updateColors() {
        x25 x25Var = this.H;
        if (x25Var != null) {
            this.I = wtb.p1(this.J / 255.0f, x25Var.b);
            this.K = wtb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
