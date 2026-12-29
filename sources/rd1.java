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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class rd1 extends View {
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
    public qd1 U;
    public String V;
    public String W;
    public final qd1[] a;
    public ubf a0;
    public final Paint b;
    public ubf b0;
    public final TextPaint c;
    public qd1 d;
    public float e;
    public float f;
    public float h;
    public float n;
    public float r;
    public float s;
    public float w;
    public float x;
    public float y;

    public rd1(Context context) {
        super(context);
        this.a = new qd1[]{new qd1(this, -1), new qd1(this, 1)};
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
    public final void a(Canvas canvas, int i, String str, qd1 qd1Var, float f, float f2, float f3, float f4, float f5) {
        if (TextUtils.isEmpty(str) || f5 <= 0.0f || f4 <= 0.0f) {
            return;
        }
        int q1 = yle.q1(f5, this.I);
        TextPaint textPaint = this.c;
        textPaint.setColor(q1);
        float f6 = this.J;
        if (f6 > 0.0f) {
            textPaint.setShadowLayer(f6, this.K, this.L, yle.q1(f5 * f5, this.M));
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
        float O = nm.O(14.0f) / Math.max(1.0f, textPaint.getTextSize());
        float f7 = (-staticLayout2.getWidth()) / 2.0f;
        float f8 = (-staticLayout2.getHeight()) / 2.0f;
        float V1 = nm.V1(this.s, O, f);
        canvas.save();
        canvas.translate(nm.V1(this.e, qd1Var.f.isEmpty() ? this.e : qd1Var.f.centerX(), f), nm.V1(this.f, qd1Var.a(), f));
        canvas.rotate(nm.V1(this.r, 0.0f, f));
        canvas.scale(V1, V1);
        canvas.translate(nm.V1(f2, f7, f), nm.V1(f3, f8, f));
        staticLayout2.draw(canvas);
        canvas.restore();
    }

    public final void b() {
        if (this.U == null) {
            return;
        }
        this.U = null;
        for (qd1 qd1Var : this.a) {
            qd1Var.i = null;
            sn snVar = qd1Var.e;
            mie mieVar = qd1Var.h;
            snVar.f(true, mieVar == null ? 0.0f : mieVar.j() + nm.M(31.0f) + nm.M(31.0f));
        }
        ubf ubfVar = this.b0;
        if (ubfVar != null) {
            ubfVar.a(Float.valueOf(1.0f));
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
        qd1[] qd1VarArr = this.a;
        qd1VarArr[0].b(charSequence == null ? null : charSequence.toString());
        qd1VarArr[1].b(charSequence2 != null ? charSequence2.toString() : null);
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
        qd1[] qd1VarArr;
        qd1 qd1Var;
        float f6;
        float c;
        Canvas canvas2 = canvas;
        boolean z3 = true;
        boolean z4 = this.U != null;
        float f7 = 1.0f;
        if (z4) {
            float elapsedRealtime = (SystemClock.elapsedRealtime() - this.T) / 320.0f;
            if (elapsedRealtime >= 1.0f) {
                b();
                f = 1.0f;
                z = false;
            } else {
                float interpolation = i63.h.getInterpolation(elapsedRealtime);
                ubf ubfVar = this.b0;
                if (ubfVar != null) {
                    ubfVar.a(Float.valueOf(interpolation));
                }
                invalidate();
                z = z4;
                f = interpolation;
            }
        } else {
            z = z4;
            f = 1.0f;
        }
        qd1[] qd1VarArr2 = this.a;
        int length = qd1VarArr2.length;
        int i = 0;
        while (i < length) {
            qd1 qd1Var2 = qd1VarArr2[i];
            sn snVar = qd1Var2.d;
            sn snVar2 = qd1Var2.e;
            Drawable drawable = qd1Var2.b;
            RectF rectF = qd1Var2.f;
            float f8 = f7;
            float e = snVar.e(qd1Var2.h != null ? z3 : false);
            mie mieVar = qd1Var2.h;
            float j = mieVar == null ? 0.0f : mieVar.j() + nm.M(31.0f) + nm.M(31.0f);
            if (z) {
                float f9 = qd1Var2.k ? qd1Var2.j : j;
                if (qd1Var2.h == null) {
                    j = qd1Var2.j;
                }
                f3 = nm.V1(f9, j, f);
                snVar2.f(z3, f3);
                if (qd1Var2 == this.U) {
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
                f3 = snVar2.f(e <= 0.0f ? z3 : false, j);
                f4 = 0.0f;
                f5 = 1.0f;
            }
            if (e <= f2 || f3 <= f2) {
                z2 = z;
                qd1VarArr = qd1VarArr2;
                rectF.setEmpty();
            } else {
                float a = qd1Var2.a();
                float M = nm.M(30.0f);
                float f10 = f3 / 2.0f;
                float f11 = f4;
                float i2 = Utilities.i(this.e, (getWidth() - nm.M(8.0f)) - f10, nm.M(8.0f) + f10);
                float f12 = M / 2.0f;
                z2 = z;
                float f13 = i2 + f10;
                qd1VarArr = qd1VarArr2;
                rectF.set(i2 - f10, a - f12, f13, a + f12);
                float V1 = nm.V1(0.8f, 1.0f, e) * qd1Var2.c.a(0.04f);
                canvas2.save();
                canvas2.scale(V1, V1, i2, a);
                int q1 = yle.q1(e, -1946157056);
                Paint paint = this.b;
                paint.setColor(q1);
                canvas2.drawRoundRect(rectF, f12, f12, paint);
                int M2 = nm.M(14.0f);
                drawable.setAlpha((int) (217.0f * e));
                int i3 = 0;
                while (i3 < 2) {
                    int M3 = (int) (i3 == 0 ? rectF.left + nm.M(10.0f) : (rectF.right - nm.M(10.0f)) - M2);
                    int i4 = (int) (a - (M2 / 2.0f));
                    int i5 = M2;
                    drawable.setBounds(M3, i4, M3 + M2, i4 + i5);
                    drawable.draw(canvas2);
                    i3++;
                    M2 = i5;
                }
                canvas2.save();
                canvas2.clipRect(rectF.left + nm.M(24.0f), rectF.top, rectF.right - nm.M(24.0f), rectF.bottom);
                mie mieVar2 = qd1Var2.i;
                if (mieVar2 == null) {
                    qd1Var = qd1Var2;
                    f6 = 0.0f;
                } else if (f11 > 0.0f) {
                    qd1Var = qd1Var2;
                    f6 = 0.0f;
                    mieVar2.c(i2 - (mieVar2.j() / 2.0f), a, e * 0.85f * f11, -1, canvas);
                } else {
                    qd1Var = qd1Var2;
                    f6 = 0.0f;
                }
                mie mieVar3 = qd1Var.h;
                if (mieVar3 != null && f5 > f6) {
                    mieVar3.c(i2 - (mieVar3.j() / 2.0f), a, e * 0.85f * f5, -1, canvas);
                }
                canvas.restore();
                canvas.restore();
            }
            i++;
            canvas2 = canvas;
            z = z2;
            qd1VarArr2 = qd1VarArr;
            z3 = true;
            f7 = 1.0f;
        }
        qd1[] qd1VarArr3 = qd1VarArr2;
        if (z) {
            qd1 qd1Var3 = this.U;
            qd1 qd1Var4 = qd1VarArr3[qd1Var3 == qd1VarArr3[0] ? (char) 1 : (char) 0];
            a(canvas, 0, this.V, qd1Var3, 1.0f - f, this.w, this.x, this.y, c(f, 0.0f, 0.25f));
            a(canvas, 1, this.W, qd1Var4, f, this.N, this.O, this.P, 1.0f - c(f, 0.75f, 1.0f));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            for (qd1 qd1Var : this.a) {
                String str = qd1Var.g;
                qd1Var.g = null;
                qd1Var.h = null;
                qd1Var.b(str);
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ubf ubfVar;
        if (motionEvent.getAction() == 0) {
            this.d = null;
            for (qd1 qd1Var : this.a) {
                if (qd1Var.h != null && qd1Var.f.contains(motionEvent.getX(), motionEvent.getY())) {
                    this.d = qd1Var;
                    qd1Var.c.c(true);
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
                qd1 qd1Var2 = this.d;
                this.d = null;
                qd1Var2.c.c(false);
                if (motionEvent.getAction() == 1 && (ubfVar = this.a0) != null) {
                    ubfVar.a(Integer.valueOf(qd1Var2.a));
                }
            }
            return true;
        }
        return false;
    }

    public void setOnClick(ubf ubfVar) {
        this.a0 = ubfVar;
    }

    public void setOnSwitchProgress(ubf ubfVar) {
        this.b0 = ubfVar;
    }
}
