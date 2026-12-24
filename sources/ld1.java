// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class ld1 extends View {
    public Layout.Alignment E;
    public int F;
    public float G;
    public float H;
    public float I;
    public int J;
    public float K;
    public float L;
    public float M;
    public final StaticLayout[] N;
    public final String[] O;
    public final float[] P;
    public long Q;
    public kd1 R;
    public String S;
    public String T;
    public cqc U;
    public cqc V;
    public final kd1[] a;
    public final Paint b;
    public final TextPaint c;
    public kd1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public ld1(Context context) {
        super(context);
        this.a = new kd1[]{new kd1(this, -1), new kd1(this, 1)};
        this.b = new Paint(1);
        this.c = new TextPaint(1);
        this.s = 1.0f;
        this.E = Layout.Alignment.ALIGN_CENTER;
        this.F = -1;
        this.N = new StaticLayout[2];
        this.O = new String[2];
        this.P = new float[4];
    }

    public static float c(float f, float f2, float f3) {
        return Utilities.i((f - f2) / (f3 - f2), 1.0f, 0.0f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006b, code lost:
    
        if (r9[r8 + 1] == r7.getTextSize()) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, int i, String str, kd1 kd1Var, float f, float f2, float f3, float f4, float f5) {
        if (TextUtils.isEmpty(str) || f5 <= 0.0f || f4 <= 0.0f) {
            return;
        }
        int p1 = p0c.p1(f5, this.F);
        TextPaint textPaint = this.c;
        textPaint.setColor(p1);
        float f6 = this.G;
        if (f6 > 0.0f) {
            textPaint.setShadowLayer(f6, this.H, this.I, p0c.p1(f5 * f5, this.J));
        } else {
            textPaint.clearShadowLayer();
        }
        int max = Math.max(1, (int) Math.ceil(f4));
        StaticLayout[] staticLayoutArr = this.N;
        StaticLayout staticLayout = staticLayoutArr[i];
        float[] fArr = this.P;
        String[] strArr = this.O;
        if (staticLayout != null && str.equals(strArr[i])) {
            int i2 = i << 1;
            if (fArr[i2] == max) {
            }
        }
        strArr[i] = str;
        int i3 = i << 1;
        fArr[i3] = max;
        fArr[i3 + 1] = textPaint.getTextSize();
        staticLayoutArr[i] = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, max).setAlignment(this.E).setBreakStrategy(0).setHyphenationFrequency(0).setIncludePad(true).setMaxLines(3).build();
        StaticLayout staticLayout2 = staticLayoutArr[i];
        float O = bm.O(14.0f) / Math.max(1.0f, textPaint.getTextSize());
        float f7 = (-staticLayout2.getWidth()) / 2.0f;
        float f8 = (-staticLayout2.getHeight()) / 2.0f;
        float V1 = bm.V1(this.s, O, f);
        canvas.save();
        canvas.translate(bm.V1(this.e, kd1Var.f.isEmpty() ? this.e : kd1Var.f.centerX(), f), bm.V1(this.f, kd1Var.a(), f));
        canvas.rotate(bm.V1(this.r, 0.0f, f));
        canvas.scale(V1, V1);
        canvas.translate(bm.V1(f2, f7, f), bm.V1(f3, f8, f));
        staticLayout2.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        if (this.R == null) {
            return;
        }
        this.R = null;
        for (kd1 kd1Var : this.a) {
            kd1Var.i = null;
            gn gnVar = kd1Var.e;
            dxb dxbVar = kd1Var.h;
            gnVar.f(true, dxbVar == null ? 0.0f : dxbVar.j() + bm.M(31.0f) + bm.M(31.0f));
        }
        cqc cqcVar = this.V;
        if (cqcVar != null) {
            cqcVar.a(Float.valueOf(1.0f));
        }
        invalidate();
    }

    public final void d(float f, float f2, float f3, float f4, float f5, float f6, TextPaint textPaint, int i, float f7, float f8, float f9, Layout.Alignment alignment) {
        boolean z = (this.e == f && this.f == f2 && this.h == f3 && this.n == f4) ? false : true;
        this.e = f;
        this.f = f2;
        this.h = f3;
        this.n = f4;
        this.r = f5;
        this.s = f6;
        this.w = f7;
        this.x = f8;
        this.y = f9;
        if (alignment != null && alignment != this.E) {
            this.E = alignment;
            StaticLayout[] staticLayoutArr = this.N;
            staticLayoutArr[1] = null;
            staticLayoutArr[0] = null;
        }
        this.F = i;
        TextPaint textPaint2 = this.c;
        textPaint2.set(textPaint);
        textPaint2.setTextAlign(Paint.Align.LEFT);
        if (Build.VERSION.SDK_INT >= 29) {
            this.G = textPaint.getShadowLayerRadius();
            this.H = textPaint.getShadowLayerDx();
            this.I = textPaint.getShadowLayerDy();
            this.J = textPaint.getShadowLayerColor();
        } else {
            this.G = 0.0f;
        }
        if (z || this.R != null) {
            invalidate();
        }
    }

    public final void e(CharSequence charSequence, CharSequence charSequence2) {
        if (this.R != null) {
            return;
        }
        kd1[] kd1VarArr = this.a;
        kd1VarArr[0].b(charSequence == null ? null : charSequence.toString());
        kd1VarArr[1].b(charSequence2 != null ? charSequence2.toString() : null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        boolean z2;
        kd1[] kd1VarArr;
        kd1 kd1Var;
        float f6;
        float c;
        Canvas canvas2 = canvas;
        boolean z3 = true;
        boolean z4 = this.R != null;
        float f7 = 1.0f;
        if (z4) {
            float elapsedRealtime = (SystemClock.elapsedRealtime() - this.Q) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z = false;
            } else {
                float interpolation = a73.h.getInterpolation(elapsedRealtime);
                cqc cqcVar = this.V;
                if (cqcVar != null) {
                    cqcVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z = z4;
                f = interpolation;
            }
        } else {
            z = z4;
            f = 1.0f;
        }
        kd1[] kd1VarArr2 = this.a;
        int length = kd1VarArr2.length;
        int i = 0;
        while (i < length) {
            kd1 kd1Var2 = kd1VarArr2[i];
            gn gnVar = kd1Var2.d;
            gn gnVar2 = kd1Var2.e;
            Drawable drawable = kd1Var2.b;
            RectF rectF = kd1Var2.f;
            float f8 = f7;
            float e = gnVar.e(kd1Var2.h != null ? z3 : false);
            dxb dxbVar = kd1Var2.h;
            float j = dxbVar == null ? 0.0f : dxbVar.j() + bm.M(31.0f) + bm.M(31.0f);
            if (z) {
                float f9 = kd1Var2.k ? kd1Var2.j : j;
                if (kd1Var2.h == null) {
                    j = kd1Var2.j;
                }
                f3 = bm.V1(f9, j, f);
                gnVar2.f(z3, f3);
                if (kd1Var2 == this.R) {
                    f2 = 0.0f;
                    c = f8 - c(f, 0.0f, 0.25f);
                    f5 = c(f, 0.5f, f8);
                } else {
                    f2 = 0.0f;
                    c = f8 - c(f, 0.0f, 0.4f);
                    f5 = c(f, 0.75f, f8);
                }
                f4 = c;
            } else {
                f2 = 0.0f;
                f3 = gnVar2.f(e <= 0.0f ? z3 : false, j);
                f4 = 0.0f;
                f5 = 1.0f;
            }
            if (e <= f2 || f3 <= f2) {
                z2 = z;
                kd1VarArr = kd1VarArr2;
                rectF.setEmpty();
            } else {
                float a = kd1Var2.a();
                float M = bm.M(30.0f);
                float f10 = f3 / 2.0f;
                float f11 = f4;
                float i2 = Utilities.i(this.e, (getWidth() - bm.M(8.0f)) - f10, bm.M(8.0f) + f10);
                float f12 = M / 2.0f;
                z2 = z;
                float f13 = i2 + f10;
                kd1VarArr = kd1VarArr2;
                rectF.set(i2 - f10, a - f12, f13, a + f12);
                float V1 = bm.V1(0.8f, 1.0f, e) * kd1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(V1, V1, i2, a);
                int p1 = p0c.p1(e, -1946157056);
                Paint paint = this.b;
                paint.setColor(p1);
                canvas2.drawRoundRect(rectF, f12, f12, paint);
                int M2 = bm.M(14.0f);
                drawable.setAlpha((int) (217.0f * e));
                int i3 = 0;
                while (i3 < 2) {
                    int M3 = (int) (i3 == 0 ? rectF.left + bm.M(10.0f) : (rectF.right - bm.M(10.0f)) - M2);
                    int i4 = (int) (a - (M2 / 2.0f));
                    int i5 = M2;
                    drawable.setBounds(M3, i4, M3 + M2, i4 + i5);
                    drawable.draw(canvas2);
                    i3++;
                    M2 = i5;
                }
                canvas2.save();
                canvas2.clipRect(rectF.left + bm.M(24.0f), rectF.top, rectF.right - bm.M(24.0f), rectF.bottom);
                dxb dxbVar2 = kd1Var2.i;
                if (dxbVar2 == null) {
                    kd1Var = kd1Var2;
                    f6 = 0.0f;
                } else if (f11 > 0.0f) {
                    kd1Var = kd1Var2;
                    f6 = 0.0f;
                    dxbVar2.c(i2 - (dxbVar2.j() / 2.0f), a, e * 0.85f * f11, -1, canvas);
                } else {
                    kd1Var = kd1Var2;
                    f6 = 0.0f;
                }
                dxb dxbVar3 = kd1Var.h;
                if (dxbVar3 != null && f5 > f6) {
                    dxbVar3.c(i2 - (dxbVar3.j() / 2.0f), a, e * 0.85f * f5, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            }
            i++;
            canvas2 = canvas;
            z = z2;
            kd1VarArr2 = kd1VarArr;
            z3 = true;
            f7 = 1.0f;
        }
        kd1[] kd1VarArr3 = kd1VarArr2;
        if (z) {
            kd1 kd1Var3 = this.R;
            kd1 kd1Var4 = kd1VarArr3[kd1Var3 == kd1VarArr3[0] ? (char) 1 : (char) 0];
            a(canvas, 0, this.S, kd1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.T, kd1Var4, f, this.K, this.L, this.M, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (kd1 kd1Var : this.a) {
                String str = kd1Var.g;
                kd1Var.g = null;
                kd1Var.h = null;
                kd1Var.b(str);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        cqc cqcVar;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (kd1 kd1Var : this.a) {
                if (kd1Var.h != null && kd1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = kd1Var;
                    kd1Var.c.c(true);
                    return true;
                }
            }
        } else if (this.d != null) {
            if (motionEvent.getAction() == 2) {
                if (!this.d.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d.c.c(false);
                    this.d = null;
                    return true;
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                kd1 kd1Var2 = this.d;
                this.d = null;
                kd1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (cqcVar = this.U) != null) {
                    cqcVar.a(Integer.valueOf(kd1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(cqc cqcVar) {
        this.U = cqcVar;
    }

    public void setOnSwitchProgress(cqc cqcVar) {
        this.V = cqcVar;
    }
}
