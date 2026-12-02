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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class oc1 extends View {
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
    public nc1 R;
    public String S;
    public String T;
    public vhc U;
    public vhc V;
    public final nc1[] a;
    public final Paint b;
    public final TextPaint c;
    public nc1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public oc1(Context context) {
        super(context);
        this.a = new nc1[]{new nc1(this, -1), new nc1(this, 1)};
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
    public final void a(Canvas canvas, int i, String str, nc1 nc1Var, float f, float f2, float f3, float f4, float f5) {
        if (TextUtils.isEmpty(str) || f5 <= 0.0f || f4 <= 0.0f) {
            return;
        }
        int p1 = etb.p1(f5, this.F);
        TextPaint textPaint = this.c;
        textPaint.setColor(p1);
        float f6 = this.G;
        if (f6 > 0.0f) {
            textPaint.setShadowLayer(f6, this.H, this.I, etb.p1(f5 * f5, this.J));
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
        float O = gl.O(14.0f) / Math.max(1.0f, textPaint.getTextSize());
        float f7 = (-staticLayout2.getWidth()) / 2.0f;
        float f8 = (-staticLayout2.getHeight()) / 2.0f;
        float S1 = gl.S1(this.s, O, f);
        canvas.save();
        canvas.translate(gl.S1(this.e, nc1Var.f.isEmpty() ? this.e : nc1Var.f.centerX(), f), gl.S1(this.f, nc1Var.a(), f));
        canvas.rotate(gl.S1(this.r, 0.0f, f));
        canvas.scale(S1, S1);
        canvas.translate(gl.S1(f2, f7, f), gl.S1(f3, f8, f));
        staticLayout2.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        if (this.R == null) {
            return;
        }
        this.R = null;
        for (nc1 nc1Var : this.a) {
            nc1Var.i = null;
            lm lmVar = nc1Var.e;
            upb upbVar = nc1Var.h;
            lmVar.e(true, upbVar == null ? 0.0f : upbVar.j() + gl.M(31.0f) + gl.M(31.0f));
        }
        vhc vhcVar = this.V;
        if (vhcVar != null) {
            vhcVar.a(Float.valueOf(1.0f));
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
        nc1[] nc1VarArr = this.a;
        nc1VarArr[0].b(charSequence == null ? null : charSequence.toString());
        nc1VarArr[1].b(charSequence2 != null ? charSequence2.toString() : null);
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
        nc1[] nc1VarArr;
        nc1 nc1Var;
        float f5;
        float c;
        Canvas canvas2 = canvas;
        boolean z3 = true;
        boolean z4 = this.R != null;
        float f6 = 1.0f;
        if (z4) {
            float elapsedRealtime = (SystemClock.elapsedRealtime() - this.Q) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z = false;
            } else {
                float interpolation = q53.h.getInterpolation(elapsedRealtime);
                vhc vhcVar = this.V;
                if (vhcVar != null) {
                    vhcVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z = z4;
                f = interpolation;
            }
        } else {
            z = z4;
            f = 1.0f;
        }
        nc1[] nc1VarArr2 = this.a;
        int length = nc1VarArr2.length;
        int i = 0;
        while (i < length) {
            nc1 nc1Var2 = nc1VarArr2[i];
            lm lmVar = nc1Var2.d;
            lm lmVar2 = nc1Var2.e;
            Drawable drawable = nc1Var2.b;
            RectF rectF = nc1Var2.f;
            float f7 = f6;
            float d = lmVar.d(nc1Var2.h != null ? z3 : false);
            upb upbVar = nc1Var2.h;
            float j = upbVar == null ? 0.0f : upbVar.j() + gl.M(31.0f) + gl.M(31.0f);
            if (z) {
                float f8 = nc1Var2.k ? nc1Var2.j : j;
                if (nc1Var2.h == null) {
                    j = nc1Var2.j;
                }
                e = gl.S1(f8, j, f);
                lmVar2.e(z3, e);
                if (nc1Var2 == this.R) {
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
                e = lmVar2.e(d <= 0.0f ? z3 : false, j);
                f3 = 0.0f;
                f4 = 1.0f;
            }
            if (d <= f2 || e <= f2) {
                z2 = z;
                nc1VarArr = nc1VarArr2;
                rectF.setEmpty();
            } else {
                float a = nc1Var2.a();
                float M = gl.M(30.0f);
                float f9 = e / 2.0f;
                float f10 = f3;
                float i2 = Utilities.i(this.e, (getWidth() - gl.M(8.0f)) - f9, gl.M(8.0f) + f9);
                float f11 = M / 2.0f;
                z2 = z;
                float f12 = i2 + f9;
                nc1VarArr = nc1VarArr2;
                rectF.set(i2 - f9, a - f11, f12, a + f11);
                float S1 = gl.S1(0.8f, 1.0f, d) * nc1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(S1, S1, i2, a);
                int p1 = etb.p1(d, -1946157056);
                Paint paint = this.b;
                paint.setColor(p1);
                canvas2.drawRoundRect(rectF, f11, f11, paint);
                int M2 = gl.M(14.0f);
                drawable.setAlpha((int) (217.0f * d));
                int i3 = 0;
                while (i3 < 2) {
                    int M3 = (int) (i3 == 0 ? rectF.left + gl.M(10.0f) : (rectF.right - gl.M(10.0f)) - M2);
                    int i4 = (int) (a - (M2 / 2.0f));
                    int i5 = M2;
                    drawable.setBounds(M3, i4, M3 + M2, i4 + i5);
                    drawable.draw(canvas2);
                    i3++;
                    M2 = i5;
                }
                canvas2.save();
                canvas2.clipRect(rectF.left + gl.M(24.0f), rectF.top, rectF.right - gl.M(24.0f), rectF.bottom);
                upb upbVar2 = nc1Var2.i;
                if (upbVar2 == null) {
                    nc1Var = nc1Var2;
                    f5 = 0.0f;
                } else if (f10 > 0.0f) {
                    nc1Var = nc1Var2;
                    f5 = 0.0f;
                    upbVar2.c(i2 - (upbVar2.j() / 2.0f), a, d * 0.85f * f10, -1, canvas);
                } else {
                    nc1Var = nc1Var2;
                    f5 = 0.0f;
                }
                upb upbVar3 = nc1Var.h;
                if (upbVar3 != null && f4 > f5) {
                    upbVar3.c(i2 - (upbVar3.j() / 2.0f), a, d * 0.85f * f4, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            }
            i++;
            canvas2 = canvas;
            z = z2;
            nc1VarArr2 = nc1VarArr;
            z3 = true;
            f6 = 1.0f;
        }
        nc1[] nc1VarArr3 = nc1VarArr2;
        if (z) {
            nc1 nc1Var3 = this.R;
            nc1 nc1Var4 = nc1VarArr3[nc1Var3 == nc1VarArr3[0] ? (char) 1 : (char) 0];
            a(canvas, 0, this.S, nc1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.T, nc1Var4, f, this.K, this.L, this.M, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (nc1 nc1Var : this.a) {
                String str = nc1Var.g;
                nc1Var.g = null;
                nc1Var.h = null;
                nc1Var.b(str);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vhc vhcVar;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (nc1 nc1Var : this.a) {
                if (nc1Var.h != null && nc1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = nc1Var;
                    nc1Var.c.c(true);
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
                nc1 nc1Var2 = this.d;
                this.d = null;
                nc1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (vhcVar = this.U) != null) {
                    vhcVar.a(Integer.valueOf(nc1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(vhc vhcVar) {
        this.U = vhcVar;
    }

    public void setOnSwitchProgress(vhc vhcVar) {
        this.V = vhcVar;
    }
}
