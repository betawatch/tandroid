// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class l25 extends u15 {
    public m25 E;
    public m25 F;
    public m25 G;
    public z25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final x25 f;
    public final g25 h;
    public final oue n;
    public final oue r;
    public oue s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public l25(x25 x25Var) {
        m25 m25Var = m25.b;
        this.E = m25Var;
        this.F = m25Var;
        this.G = m25Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = x25Var;
        this.h = x25Var instanceof g25 ? (g25) x25Var : null;
        char c = x25Var instanceof b35 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            oue i25Var = i >= 29 ? new i25(this) : new h25(this, false);
            this.n = i25Var;
            this.r = i25Var;
        } else if (i >= 33) {
            this.n = new k25(this);
            this.r = new i25(this);
        } else if (i >= 31) {
            this.n = new j25(this);
            this.r = new i25(this);
        } else {
            this.n = new h25(this, true);
            this.r = new h25(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // u15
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
    
        if ((r0 instanceof h25) != false) goto L10;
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

    @Override // u15
    public final boolean e() {
        return this.s.d();
    }

    @Override // u15
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // u15
    public final void g(w25 w25Var) {
        boolean z = w25Var.a;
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

    @Override // u15
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof h25);
    }

    public final LinearGradient l(m25 m25Var, float f, float f2, int i, int i2) {
        int i3 = m25Var == null ? -1 : m25Var.a;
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
        y45.a(y45.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // u15, ptb
    public final void updateColors() {
        z25 z25Var = this.H;
        if (z25Var != null) {
            this.I = wtb.p1(this.J / 255.0f, z25Var.b);
            this.K = wtb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
