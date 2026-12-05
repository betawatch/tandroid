// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.Build;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class t25 extends c25 {
    public u25 E;
    public u25 F;
    public u25 G;
    public h35 H;
    public int I;
    public short J;
    public int K;
    public short L;
    public final RectF M;
    public final f35 f;
    public final o25 h;
    public final ewe n;
    public final ewe r;
    public ewe s;
    public boolean w = true;
    public boolean x = true;
    public int y = 1;

    public t25(f35 f35Var) {
        u25 u25Var = u25.b;
        this.E = u25Var;
        this.F = u25Var;
        this.G = u25Var;
        this.J = (short) 255;
        this.L = (short) 255;
        this.M = new RectF();
        this.f = f35Var;
        this.h = f35Var instanceof o25 ? (o25) f35Var : null;
        char c = f35Var instanceof j35 ? (char) 2 : (char) 1;
        int i = Build.VERSION.SDK_INT;
        if (c == 2) {
            ewe q25Var = i >= 29 ? new q25(this) : new p25(this, false);
            this.n = q25Var;
            this.r = q25Var;
        } else if (i >= 33) {
            this.n = new s25(this);
            this.r = new q25(this);
        } else if (i >= 31) {
            this.n = new r25(this);
            this.r = new q25(this);
        } else {
            this.n = new p25(this, true);
            this.r = new p25(this, false);
        }
        g(this.b);
    }

    public static float k(float f, int i, int i2) {
        return (((float) Math.floor((f - r3) / r4)) * i2) + i;
    }

    @Override // c25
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
    
        if ((r0 instanceof p25) != false) goto L10;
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
            ewe eweVar = this.s;
            eweVar.getClass();
        }
        this.s.c(canvas);
        canvas.restore();
    }

    @Override // c25
    public final boolean e() {
        return this.s.d();
    }

    @Override // c25
    public final void f(int i) {
        this.s.e(i / 255.0f);
        invalidateSelf();
    }

    @Override // c25
    public final void g(e35 e35Var) {
        boolean z = e35Var.a;
        ewe eweVar = this.r;
        ewe eweVar2 = z ? this.n : eweVar;
        ewe eweVar3 = this.s;
        if (eweVar3 != eweVar2) {
            if (eweVar3 != null) {
                eweVar3.b();
            }
            this.s = eweVar2;
            eweVar2.e(this.c / 255.0f);
            if (this.s == eweVar) {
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

    @Override // c25
    public final boolean j() {
        this.s.getClass();
        return !(r0 instanceof p25);
    }

    public final LinearGradient l(u25 u25Var, float f, float f2, int i, int i2) {
        int i3 = u25Var == null ? -1 : u25Var.a;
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
        g55.a(g55.i, i, iArr);
        int i5 = this.y;
        return (i5 == 1 || i5 == 4) ? new LinearGradient(0.0f, max2, 0.0f, f6, iArr, (float[]) null, Shader.TileMode.CLAMP) : new LinearGradient(max2, 0.0f, f6, 0.0f, iArr, (float[]) null, Shader.TileMode.CLAMP);
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.w = true;
        this.x = true;
    }

    @Override // c25, evb
    public final void updateColors() {
        h35 h35Var = this.H;
        if (h35Var != null) {
            this.I = lvb.p1(this.J / 255.0f, h35Var.b);
            this.K = lvb.p1(this.L / 255.0f, this.H.b);
        }
        this.w = true;
        this.x = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
