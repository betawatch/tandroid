// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class e45 extends n35 {
    public f45 E;
    public f45 F;
    public f45 G;
    public s45 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final q45 f;
    public final z35 h;
    public final fxe n;
    public final fxe r;
    public fxe s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public e45(q45 q45Var) {
        f45 f45Var = f45.b;
        this.E = f45Var;
        this.F = f45Var;
        this.G = f45Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = q45Var;
        this.h = q45Var instanceof z35 ? (z35) q45Var : null;
        char c = q45Var instanceof u45 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            fxe b45Var = i >= 29 ? new b45(this) : new a45(this, false);
            this.n = b45Var;
            this.r = b45Var;
        } else if (i >= 33) {
            this.n = new d45(this);
            this.r = new b45(this);
        } else if (i >= 31) {
            this.n = new c45(this);
            this.r = new b45(this);
        } else {
            this.n = new a45(this, true);
            this.r = new a45(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // n35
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
    
        if ((r0 instanceof a45) != false) goto L10;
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
            fxe fxeVar = this.s;
            fxeVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // n35
    public final boolean e() {
        return this.s.d();
    }

    @Override // n35
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // n35
    public final void g(p45 p45Var) {
        boolean z = p45Var.a;
        fxe fxeVar = this.r;
        fxe fxeVar2 = z ? this.n : fxeVar;
        fxe fxeVar3 = this.s;
        if (fxeVar3 != fxeVar2) {
            if (fxeVar3 != null) {
                fxeVar3.b();
            }
            this.s = fxeVar2;
            fxeVar2.e(this.c / 255.0f);
            if (this.s == fxeVar) {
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

    @Override // n35
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof a45);
    }

    public final LinearGradient l(f45 f45Var, float f, float f2, int i, int i2) {
        int i3 = f45Var == null ? -1 : f45Var.a;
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
        q65.a(q65.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // n35
    public final void updateColors() {
        s45 s45Var = this.H;
        if (s45Var != null) {
            this.I = nwb.r1(this.J / 255.0f, s45Var.b);
            this.K = nwb.r1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
