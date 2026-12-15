// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class s45 extends c45 {
    public t45 E;
    public t45 F;
    public t45 G;
    public j55 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final e55 f;
    public final n45 h;
    public final ize n;
    public final ize r;
    public ize s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public s45(e55 e55Var) {
        t45 t45Var = t45.b;
        this.E = t45Var;
        this.F = t45Var;
        this.G = t45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = e55Var;
        this.h = e55Var instanceof n45 ? (n45) e55Var : null;
        char c = e55Var instanceof l55 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            ize p45Var = i >= 29 ? new p45(this) : new o45(this, false);
            this.n = p45Var;
            this.r = p45Var;
        } else if (i >= 33) {
            this.n = new r45(this);
            this.r = new p45(this);
        } else if (i >= 31) {
            this.n = new q45(this);
            this.r = new p45(this);
        } else {
            this.n = new o45(this, true);
            this.r = new o45(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // c45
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
    
        if ((r0 instanceof o45) != false) goto L10;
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
            ize izeVar = this.s;
            izeVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // c45
    public final boolean e() {
        return this.s.d();
    }

    @Override // c45
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // c45
    public final void g(d55 d55Var) {
        boolean z = d55Var.a;
        ize izeVar = this.r;
        ize izeVar2 = z ? this.n : izeVar;
        ize izeVar3 = this.s;
        if (izeVar3 != izeVar2) {
            if (izeVar3 != null) {
                izeVar3.b();
            }
            this.s = izeVar2;
            izeVar2.e(this.c / 255.0f);
            if (this.s == izeVar) {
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

    @Override // c45
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof o45);
    }

    public final LinearGradient l(t45 t45Var, float f, float f2, int i, int i2) {
        int i3 = t45Var == null ? -1 : t45Var.a;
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
        j75.a(j75.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // c45, xxb
    public final void updateColors() {
        j55 j55Var = this.H;
        if (j55Var != null) {
            this.I = eyb.p1(this.J / 255.0f, j55Var.b);
            this.K = eyb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
