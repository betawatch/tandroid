// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class j65 extends t55 {
    public k65 H;
    public k65 I;
    public k65 J;
    public a75 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final v65 f;
    public final e65 h;
    public final iqh n;
    public final iqh r;
    public iqh s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public j65(v65 v65Var) {
        k65 k65Var = k65.b;
        this.H = k65Var;
        this.I = k65Var;
        this.J = k65Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = v65Var;
        this.h = v65Var instanceof e65 ? (e65) v65Var : null;
        char c = v65Var instanceof c75 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            iqh g65Var = i >= 29 ? new g65(this) : new f65(this, false);
            this.n = g65Var;
            this.r = g65Var;
        } else if (i >= 33) {
            this.n = new i65(this);
            this.r = new g65(this);
        } else if (i >= 31) {
            this.n = new h65(this);
            this.r = new g65(this);
        } else {
            this.n = new f65(this, true);
            this.r = new f65(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // t55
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
    
        if ((r0 instanceof f65) != false) goto L10;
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
            iqh iqhVar = this.s;
            iqhVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // t55
    public final boolean e() {
        return this.s.d();
    }

    @Override // t55
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // t55
    public final void g(u65 u65Var) {
        boolean z = u65Var.a;
        iqh iqhVar = this.r;
        iqh iqhVar2 = z ? this.n : iqhVar;
        iqh iqhVar3 = this.s;
        if (iqhVar3 != iqhVar2) {
            if (iqhVar3 != null) {
                iqhVar3.b();
            }
            this.s = iqhVar2;
            iqhVar2.e(this.c / 255.0f);
            if (this.s == iqhVar) {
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

    @Override // t55
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof f65);
    }

    public final LinearGradient l(k65 k65Var, float f, float f2, int i, int i2) {
        int i3 = k65Var == null ? -1 : k65Var.a;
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
        a95.a(a95.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // t55, rle
    public final void updateColors() {
        a75 a75Var = this.K;
        if (a75Var != null) {
            this.L = yle.q1(this.M / 255.0f, a75Var.b);
            this.N = yle.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
