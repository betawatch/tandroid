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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class fe1 extends View {
    public Layout.Alignment H;
    public int I;
    public float J;
    public float K;
    public float L;
    public int M;
    public float N;
    public float O;
    public float P;
    public final StaticLayout[] Q;
    public final String[] R;
    public final float[] S;
    public long T;
    public ee1 U;
    public String V;
    public String W;
    public final ee1[] a;
    public yvc a0;
    public final Paint b;
    public yvc b0;
    public final TextPaint c;
    public ee1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public fe1(Context context) {
        super(context);
        this.a = new ee1[]{new ee1(this, -1), new ee1(this, 1)};
        this.b = new Paint(1);
        this.c = new TextPaint(1);
        this.s = 1.0f;
        this.H = Layout.Alignment.ALIGN_CENTER;
        this.I = -1;
        this.Q = new StaticLayout[2];
        this.R = new String[2];
        this.S = new float[4];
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
    public final void a(Canvas canvas, int i, String str, ee1 ee1Var, float f, float f2, float f3, float f4, float f5) {
        if (TextUtils.isEmpty(str) || f5 <= 0.0f || f4 <= 0.0f) {
            return;
        }
        int p1 = j6c.p1(f5, this.I);
        TextPaint textPaint = this.c;
        textPaint.setColor(p1);
        float f6 = this.J;
        if (f6 > 0.0f) {
            textPaint.setShadowLayer(f6, this.K, this.L, j6c.p1(f5 * f5, this.M));
        } else {
            textPaint.clearShadowLayer();
        }
        int max = Math.max(1, (int) Math.ceil(f4));
        StaticLayout[] staticLayoutArr = this.Q;
        StaticLayout staticLayout = staticLayoutArr[i];
        float[] fArr = this.S;
        String[] strArr = this.R;
        if (staticLayout != null && str.equals(strArr[i])) {
            int i2 = i << 1;
            if (fArr[i2] == max) {
            }
        }
        strArr[i] = str;
        int i3 = i << 1;
        fArr[i3] = max;
        fArr[i3 + 1] = textPaint.getTextSize();
        staticLayoutArr[i] = StaticLayout.Builder.obtain(str, 0, str.length(), textPaint, max).setAlignment(this.H).setBreakStrategy(0).setHyphenationFrequency(0).setIncludePad(true).setMaxLines(3).build();
        StaticLayout staticLayout2 = staticLayoutArr[i];
        float O = cm.O(14.0f) / Math.max(1.0f, textPaint.getTextSize());
        float f7 = (-staticLayout2.getWidth()) / 2.0f;
        float f8 = (-staticLayout2.getHeight()) / 2.0f;
        float U1 = cm.U1(this.s, O, f);
        canvas.save();
        canvas.translate(cm.U1(this.e, ee1Var.f.isEmpty() ? this.e : ee1Var.f.centerX(), f), cm.U1(this.f, ee1Var.a(), f));
        canvas.rotate(cm.U1(this.r, 0.0f, f));
        canvas.scale(U1, U1);
        canvas.translate(cm.U1(f2, f7, f), cm.U1(f3, f8, f));
        staticLayout2.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        if (this.U == null) {
            return;
        }
        this.U = null;
        for (ee1 ee1Var : this.a) {
            ee1Var.i = null;
            hn hnVar = ee1Var.e;
            y2c y2cVar = ee1Var.h;
            hnVar.e(true, y2cVar == null ? 0.0f : y2cVar.j() + cm.M(31.0f) + cm.M(31.0f));
        }
        yvc yvcVar = this.b0;
        if (yvcVar != null) {
            yvcVar.a(Float.valueOf(1.0f));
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
        if (alignment != null && alignment != this.H) {
            this.H = alignment;
            StaticLayout[] staticLayoutArr = this.Q;
            staticLayoutArr[1] = null;
            staticLayoutArr[0] = null;
        }
        this.I = i;
        TextPaint textPaint2 = this.c;
        textPaint2.set(textPaint);
        textPaint2.setTextAlign(Paint.Align.LEFT);
        if (Build.VERSION.SDK_INT >= 29) {
            this.J = textPaint.getShadowLayerRadius();
            this.K = textPaint.getShadowLayerDx();
            this.L = textPaint.getShadowLayerDy();
            this.M = textPaint.getShadowLayerColor();
        } else {
            this.J = 0.0f;
        }
        if (z || this.U != null) {
            invalidate();
        }
    }

    public final void e(CharSequence charSequence, CharSequence charSequence2) {
        if (this.U != null) {
            return;
        }
        ee1[] ee1VarArr = this.a;
        ee1VarArr[0].b(charSequence == null ? null : charSequence.toString());
        ee1VarArr[1].b(charSequence2 != null ? charSequence2.toString() : null);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        boolean z;
        float f;
        float f2;
        float e;
        float f3;
        float f4;
        boolean z2;
        ee1[] ee1VarArr;
        ee1 ee1Var;
        float f5;
        float c;
        Canvas canvas2 = canvas;
        boolean z3 = true;
        boolean z4 = this.U != null;
        float f6 = 1.0f;
        if (z4) {
            float elapsedRealtime = (SystemClock.elapsedRealtime() - this.T) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z = false;
            } else {
                float interpolation = i83.h.getInterpolation(elapsedRealtime);
                yvc yvcVar = this.b0;
                if (yvcVar != null) {
                    yvcVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z = z4;
                f = interpolation;
            }
        } else {
            z = z4;
            f = 1.0f;
        }
        ee1[] ee1VarArr2 = this.a;
        int length = ee1VarArr2.length;
        int i = 0;
        while (i < length) {
            ee1 ee1Var2 = ee1VarArr2[i];
            hn hnVar = ee1Var2.d;
            hn hnVar2 = ee1Var2.e;
            Drawable drawable = ee1Var2.b;
            RectF rectF = ee1Var2.f;
            float f7 = f6;
            float d = hnVar.d(ee1Var2.h != null ? z3 : false);
            y2c y2cVar = ee1Var2.h;
            float j = y2cVar == null ? 0.0f : y2cVar.j() + cm.M(31.0f) + cm.M(31.0f);
            if (z) {
                float f8 = ee1Var2.k ? ee1Var2.j : j;
                if (ee1Var2.h == null) {
                    j = ee1Var2.j;
                }
                e = cm.U1(f8, j, f);
                hnVar2.e(z3, e);
                if (ee1Var2 == this.U) {
                    f2 = 0.0f;
                    c = f7 - c(f, 0.0f, 0.25f);
                    f4 = c(f, 0.5f, f7);
                } else {
                    f2 = 0.0f;
                    c = f7 - c(f, 0.0f, 0.4f);
                    f4 = c(f, 0.75f, f7);
                }
                f3 = c;
            } else {
                f2 = 0.0f;
                e = hnVar2.e(d <= 0.0f ? z3 : false, j);
                f3 = 0.0f;
                f4 = 1.0f;
            }
            if (d <= f2 || e <= f2) {
                z2 = z;
                ee1VarArr = ee1VarArr2;
                rectF.setEmpty();
            } else {
                float a = ee1Var2.a();
                float M = cm.M(30.0f);
                float f9 = e / 2.0f;
                float f10 = f3;
                float i2 = Utilities.i(this.e, (getWidth() - cm.M(8.0f)) - f9, cm.M(8.0f) + f9);
                float f11 = M / 2.0f;
                z2 = z;
                float f12 = i2 + f9;
                ee1VarArr = ee1VarArr2;
                rectF.set(i2 - f9, a - f11, f12, a + f11);
                float U1 = cm.U1(0.8f, 1.0f, d) * ee1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(U1, U1, i2, a);
                int p1 = j6c.p1(d, -1946157056);
                Paint paint = this.b;
                paint.setColor(p1);
                canvas2.drawRoundRect(rectF, f11, f11, paint);
                int M2 = cm.M(14.0f);
                drawable.setAlpha((int) (217.0f * d));
                int i3 = 0;
                while (i3 < 2) {
                    int M3 = (int) (i3 == 0 ? rectF.left + cm.M(10.0f) : (rectF.right - cm.M(10.0f)) - M2);
                    int i4 = (int) (a - (M2 / 2.0f));
                    int i5 = M2;
                    drawable.setBounds(M3, i4, M3 + M2, i4 + i5);
                    drawable.draw(canvas2);
                    i3++;
                    M2 = i5;
                }
                canvas2.save();
                canvas2.clipRect(rectF.left + cm.M(24.0f), rectF.top, rectF.right - cm.M(24.0f), rectF.bottom);
                y2c y2cVar2 = ee1Var2.i;
                if (y2cVar2 == null) {
                    ee1Var = ee1Var2;
                    f5 = 0.0f;
                } else if (f10 > 0.0f) {
                    ee1Var = ee1Var2;
                    f5 = 0.0f;
                    y2cVar2.c(i2 - (y2cVar2.j() / 2.0f), a, d * 0.85f * f10, -1, canvas);
                } else {
                    ee1Var = ee1Var2;
                    f5 = 0.0f;
                }
                y2c y2cVar3 = ee1Var.h;
                if (y2cVar3 != null && f4 > f5) {
                    y2cVar3.c(i2 - (y2cVar3.j() / 2.0f), a, d * 0.85f * f4, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            }
            i++;
            canvas2 = canvas;
            z = z2;
            ee1VarArr2 = ee1VarArr;
            z3 = true;
            f6 = 1.0f;
        }
        ee1[] ee1VarArr3 = ee1VarArr2;
        if (z) {
            ee1 ee1Var3 = this.U;
            ee1 ee1Var4 = ee1VarArr3[ee1Var3 == ee1VarArr3[0] ? (char) 1 : (char) 0];
            a(canvas, 0, this.V, ee1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.W, ee1Var4, f, this.N, this.O, this.P, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (ee1 ee1Var : this.a) {
                String str = ee1Var.g;
                ee1Var.g = null;
                ee1Var.h = null;
                ee1Var.b(str);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yvc yvcVar;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (ee1 ee1Var : this.a) {
                if (ee1Var.h != null && ee1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = ee1Var;
                    ee1Var.c.c(true);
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
                ee1 ee1Var2 = this.d;
                this.d = null;
                ee1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (yvcVar = this.a0) != null) {
                    yvcVar.a(Integer.valueOf(ee1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(yvc yvcVar) {
        this.a0 = yvcVar;
    }

    public void setOnSwitchProgress(yvc yvcVar) {
        this.b0 = yvcVar;
    }
}
