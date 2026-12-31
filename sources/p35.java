// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class p35 extends z25 {
    public q35 H;
    public q35 I;
    public q35 J;
    public g45 K;
    public int L;
    public short M;
    public int N;
    public short O;
    public final RectF P;
    public final b45 f;
    public final k35 h;
    public final qyh n;
    public final qyh r;
    public qyh s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public p35(b45 b45Var) {
        q35 q35Var = q35.b;
        this.H = q35Var;
        this.I = q35Var;
        this.J = q35Var;
        this.M = (short) 255;
        this.O = (short) 255;
        this.P = new RectF();
        this.f = b45Var;
        this.h = b45Var instanceof k35 ? (k35) b45Var : null;
        char c = b45Var instanceof i45 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            qyh m35Var = i >= 29 ? new m35(this) : new l35(this, false);
            this.n = m35Var;
            this.r = m35Var;
        } else if (i >= 33) {
            this.n = new o35(this);
            this.r = new m35(this);
        } else if (i >= 31) {
            this.n = new n35(this);
            this.r = new m35(this);
        } else {
            this.n = new l35(this, true);
            this.r = new l35(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // z25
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
    
        if ((r0 instanceof l35) != false) goto L10;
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
            qyh qyhVar = this.s;
            qyhVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // z25
    public final boolean e() {
        return this.s.d();
    }

    @Override // z25
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // z25
    public final void g(a45 a45Var) {
        boolean z = a45Var.a;
        qyh qyhVar = this.r;
        qyh qyhVar2 = z ? this.n : qyhVar;
        qyh qyhVar3 = this.s;
        if (qyhVar3 != qyhVar2) {
            if (qyhVar3 != null) {
                qyhVar3.b();
            }
            this.s = qyhVar2;
            qyhVar2.e(this.c / 255.0f);
            if (this.s == qyhVar) {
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

    @Override // z25
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof l35);
    }

    public final LinearGradient l(q35 q35Var, float f, float f2, int i, int i2) {
        int i3 = q35Var == null ? -1 : q35Var.a;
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
        f65.a(f65.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // z25, tue
    public final void updateColors() {
        g45 g45Var = this.K;
        if (g45Var != null) {
            this.L = ave.q1(this.M / 255.0f, g45Var.b);
            this.N = ave.q1(this.O / 255.0f, this.K.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
