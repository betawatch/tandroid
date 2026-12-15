// default package

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.AnimationUtils;
import j$.util.function.Consumer$-CC;
import java.util.function.Consumer;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o89 implements Consumer {
    public final /* synthetic */ v89 a;
    public final /* synthetic */ b89 b;
    public final /* synthetic */ f89 c;

    public /* synthetic */ o89(v89 v89Var, b89 b89Var, f89 f89Var) {
        this.a = v89Var;
        this.b = b89Var;
        this.c = f89Var;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        int[] iArr;
        float f;
        float max;
        RectF rectF;
        float f2;
        float f3;
        float f4;
        Paint paint;
        int[] iArr2;
        Paint paint2;
        Canvas canvas;
        float f5;
        Canvas canvas2;
        float f6;
        float f7;
        float f8;
        b89 b89Var;
        Canvas canvas3 = (Canvas) obj;
        v89 v89Var = this.a;
        float[] fArr = v89Var.T;
        int[] iArr3 = v89Var.V;
        int[] iArr4 = v89Var.U;
        RectF rectF2 = v89Var.S;
        RectF rectF3 = v89Var.i0;
        Paint paint3 = v89Var.P;
        Paint paint4 = v89Var.K;
        int[] iArr5 = v89Var.N;
        Paint paint5 = v89Var.h0;
        int[] iArr6 = v89Var.M;
        Paint paint6 = v89Var.R;
        Matrix matrix = v89Var.Q;
        b89 b89Var2 = this.b;
        if (b89Var2.isVerticalScrollBarEnabled()) {
            b89Var2.setVerticalScrollBarEnabled(false);
        }
        if (v89Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            t89 t89Var = v89Var.h;
            if (t89Var != null) {
                v89Var.f0 = true;
                v89.b0(t89Var);
            }
        }
        if (v89Var.h == null || Float.isNaN(v89Var.L)) {
            return;
        }
        j99 j99Var = v89Var.d;
        float l = j99Var != null ? j99Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - j99Var.e6) / 150.0f)) - 1.0E-4f : !j99Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - j99Var.d6) / 470.0f) : 1.0f;
        j99 j99Var2 = v89Var.d;
        boolean z = j99Var2 != null && j99Var2.h1 > 0.5f;
        float l2 = j99Var2 != null ? Utilities.l(j99Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float i = ds1.i(f9, f9, f9, 1.0f);
        float V0 = z2 ? v89Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(b89Var2.getScaleX(), (0.25f * i) + 0.75f);
        }
        if (z2) {
            rectF = rectF2;
            f2 = 1.0f;
            f3 = Math.min(1.0f, l2 / 0.55f);
        } else {
            rectF = rectF2;
            f2 = 1.0f;
            f3 = 1.0f;
        }
        if (V0 < 0.0f || f >= f2) {
            f4 = f2;
        } else {
            f4 = f2;
            v89Var.d.invalidate();
        }
        if (max < f4) {
            b89Var2.postInvalidateOnAnimation();
        }
        if (b89Var2.getScaleX() != max) {
            View view = b89Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == v89Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(v89Var.L) ? b89Var2.getHeight() : Math.max(0.0f, Math.min(b89Var2.getHeight(), v89Var.L - f11));
            b89Var2.setPivotX(b89Var2.getWidth() / 2.0f);
            b89Var2.setPivotY(height);
            b89Var2.setScaleX(max);
            b89Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (b89Var2.getAlpha() != f3) {
            b89Var2.setAlpha(f3);
        }
        b89Var2.getLocationOnScreen(iArr6);
        v89Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = b89Var2.getScaleY() > 0.01f ? b89Var2.getScaleY() : 1.0f;
        float width = b89Var2.getWidth();
        if (v89Var.W == null) {
            LinearGradient k0 = v89.k0(false);
            v89Var.W = k0;
            paint4.setShader(k0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient k02 = v89.k0(true);
            v89Var.O = k02;
            paint3.setShader(k02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        f89 f89Var = this.c;
        f89Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((bm.M(12.0f) + f89Var.getHeight()) / scaleY) + f14;
        n14 n14Var = v89Var.y;
        if (n14Var != null) {
            float height2 = (f13 + f89Var.getHeight()) - v89Var.d0;
            paint2 = paint3;
            if (n14Var.L != height2) {
                n14Var.L = height2;
                n14Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        f89Var.getLocationOnScreen(v89Var.j0);
        b89Var2.getLocationOnScreen(v89Var.k0);
        float scaleX = (r0[0] - r4[0]) / b89Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((v89Var.b0 / scaleY) + scaleX, (v89Var.c0 / scaleY) + f14, ((f89Var.getWidth() - v89Var.b0) / scaleY) + scaleX, ((f89Var.getHeight() - v89Var.d0) / f15) + f14);
        paint6.setAlpha(rv7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        v89Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = bm.M(10.0f);
        float f16 = ((v89Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        v89Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, bm.M(200.0f) + b89Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        j99 j99Var3 = v89Var.d;
        float f19 = 90.0f;
        if (j99Var3 != null) {
            v89Var.e0 = v89Var.r - (j99Var3.H0() - bm.M(8.0f));
            float translationY = f89Var.getTranslationY();
            float f20 = v89Var.e0;
            if (translationY != f20) {
                f89Var.setTranslationY(f20);
                f89Var.invalidate();
            }
            if (f18 >= 1.0f) {
                f7 = 1.0f;
                f8 = 1.0f;
            } else if (f18 >= 0.0f) {
                float max2 = Math.max(0.0f, Math.min(1.0f, f18));
                float f21 = 1.0f - max2;
                f7 = Math.min(1.0f, max2 / 0.35f);
                f8 = ((1.0f - ((f21 * f21) * f21)) * 0.15f) + 0.85f;
            } else {
                float max3 = Math.max(0.0f, Math.min(1.0f, ((-f18) * 150.0f) / 90.0f));
                f8 = ds1.i(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (f89Var.getScaleX() != f8) {
                f89Var.setPivotX(f89Var.getWidth() / 2.0f);
                f89Var.setPivotY(f89Var.getHeight() / 2.0f);
                f89Var.setScaleX(f8);
                f89Var.setScaleY(f8);
                f89Var.invalidate();
            }
            if (f89Var.getAlpha() != f7) {
                f89Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (b89Var = v89Var.a0) != null) {
                b89Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = v89Var.L - f12;
        int i2 = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i2 >= b89Var2.getChildCount()) {
                break;
            }
            View childAt = b89Var2.getChildAt(i2);
            if (childAt instanceof a89) {
                a89 a89Var = (a89) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float B = zu2.B(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (j99.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f24));
                        f6 = ds1.i(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (a89Var.r != f6) {
                    a89Var.r = f6;
                    a89Var.invalidate();
                }
            } else {
                canvas2 = canvas4;
            }
            i2++;
            f19 = f24;
            canvas4 = canvas2;
        }
        Canvas canvas5 = canvas4;
        if (!z3 || f23 <= 0.0f) {
            canvas = canvas5;
            f5 = 1.0f;
        } else {
            float B2 = zu2.B(f22, max4, f23, 1.0f);
            if (v89Var.g0 == null) {
                v89Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
            }
            if (l >= 0.0f) {
                float max6 = f22 - (Math.max(-1.0f, ((l * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / B2)) * f23);
                f5 = 1.0f;
                matrix.setScale(1.0f, f23);
                matrix.postTranslate(0.0f, max6 - (f23 / 2.0f));
            } else {
                f5 = 1.0f;
                float max7 = (Math.max(-1.0f, (((-l) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, B2 - 1.0f))) * f23) + max4;
                matrix.setScale(1.0f, f23);
                matrix.postTranslate(0.0f, max7 - (f23 / 2.0f));
            }
            v89Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(v89Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, b89Var2.getHeight(), paint7);
            b89Var2.invalidate();
        }
        n14 n14Var2 = v89Var.y;
        if (n14Var2 != null) {
            RectF rectF4 = n14Var2.G;
            if (n14Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = n14Var2.E;
            v89Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            b89Var2.getLocationOnScreen(iArr7);
            float scaleX2 = b89Var2.getScaleX() > 0.01f ? b89Var2.getScaleX() : f5;
            float scaleY2 = b89Var2.getScaleY() > 0.01f ? b89Var2.getScaleY() : f5;
            float f25 = iArr4[0] - iArr7[0];
            float f26 = iArr4[1] - iArr7[1];
            rectF5.set((rectF5.left + f25) / scaleX2, (rectF5.top + f26) / scaleY2, (rectF5.right + f25) / scaleX2, (rectF5.bottom + f26) / scaleY2);
            fArr[0] = fArr[0] / scaleY2;
            paint6.setAlpha((int) (fArr[1] * 255.0f));
            float f27 = fArr[0];
            canvas.drawRoundRect(rectF5, f27, f27, paint6);
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
