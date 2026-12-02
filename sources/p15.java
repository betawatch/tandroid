// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class p15 extends y05 {
    public q15 E;
    public q15 F;
    public q15 G;
    public d25 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final b25 f;
    public final k15 h;
    public final qte n;
    public final qte r;
    public qte s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public p15(b25 b25Var) {
        q15 q15Var = q15.b;
        this.E = q15Var;
        this.F = q15Var;
        this.G = q15Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = b25Var;
        this.h = b25Var instanceof k15 ? (k15) b25Var : null;
        char c = b25Var instanceof f25 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            qte m15Var = i >= 29 ? new m15(this) : new l15(this, false);
            this.n = m15Var;
            this.r = m15Var;
        } else if (i >= 33) {
            this.n = new o15(this);
            this.r = new m15(this);
        } else if (i >= 31) {
            this.n = new n15(this);
            this.r = new m15(this);
        } else {
            this.n = new l15(this, true);
            this.r = new l15(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // y05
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
    
        if ((r0 instanceof l15) != false) goto L10;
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
            qte qteVar = this.s;
            qteVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // y05
    public final boolean e() {
        return this.s.d();
    }

    @Override // y05
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // y05
    public final void g(a25 a25Var) {
        boolean z = a25Var.a;
        qte qteVar = this.r;
        qte qteVar2 = z ? this.n : qteVar;
        qte qteVar3 = this.s;
        if (qteVar3 != qteVar2) {
            if (qteVar3 != null) {
                qteVar3.b();
            }
            this.s = qteVar2;
            qteVar2.e(this.c / 255.0f);
            if (this.s == qteVar) {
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

    @Override // y05
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof l15);
    }

    public final LinearGradient l(q15 q15Var, float f, float f2, int i, int i2) {
        int i3 = q15Var == null ? -1 : q15Var.a;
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
        c45.a(c45.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // y05
    public final void updateColors() {
        d25 d25Var = this.H;
        if (d25Var != null) {
            this.I = etb.p1(this.J / 255.0f, d25Var.b);
            this.K = etb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
