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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r89 implements Consumer {
    public final /* synthetic */ y89 a;
    public final /* synthetic */ e89 b;
    public final /* synthetic */ i89 c;

    public /* synthetic */ r89(y89 y89Var, e89 e89Var, i89 i89Var) {
        this.a = y89Var;
        this.b = e89Var;
        this.c = i89Var;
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
        e89 e89Var;
        Canvas canvas3 = (Canvas) obj;
        y89 y89Var = this.a;
        float[] fArr = y89Var.T;
        int[] iArr3 = y89Var.V;
        int[] iArr4 = y89Var.U;
        RectF rectF2 = y89Var.S;
        RectF rectF3 = y89Var.i0;
        Paint paint3 = y89Var.P;
        Paint paint4 = y89Var.K;
        int[] iArr5 = y89Var.N;
        Paint paint5 = y89Var.h0;
        int[] iArr6 = y89Var.M;
        Paint paint6 = y89Var.R;
        Matrix matrix = y89Var.Q;
        e89 e89Var2 = this.b;
        if (e89Var2.isVerticalScrollBarEnabled()) {
            e89Var2.setVerticalScrollBarEnabled(false);
        }
        if (y89Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            w89 w89Var = y89Var.h;
            if (w89Var != null) {
                y89Var.f0 = true;
                y89.b0(w89Var);
            }
        }
        if (y89Var.h == null || Float.isNaN(y89Var.L)) {
            return;
        }
        m99 m99Var = y89Var.d;
        float l = m99Var != null ? m99Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - m99Var.e6) / 150.0f)) - 1.0E-4f : !m99Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - m99Var.d6) / 470.0f) : 1.0f;
        m99 m99Var2 = y89Var.d;
        boolean z = m99Var2 != null && m99Var2.h1 > 0.5f;
        float l2 = m99Var2 != null ? Utilities.l(m99Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float i = ds1.i(f9, f9, f9, 1.0f);
        float V0 = z2 ? y89Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(e89Var2.getScaleX(), (0.25f * i) + 0.75f);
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
            y89Var.d.invalidate();
        }
        if (max < f4) {
            e89Var2.postInvalidateOnAnimation();
        }
        if (e89Var2.getScaleX() != max) {
            View view = e89Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == y89Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(y89Var.L) ? e89Var2.getHeight() : Math.max(0.0f, Math.min(e89Var2.getHeight(), y89Var.L - f11));
            e89Var2.setPivotX(e89Var2.getWidth() / 2.0f);
            e89Var2.setPivotY(height);
            e89Var2.setScaleX(max);
            e89Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (e89Var2.getAlpha() != f3) {
            e89Var2.setAlpha(f3);
        }
        e89Var2.getLocationOnScreen(iArr6);
        y89Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = e89Var2.getScaleY() > 0.01f ? e89Var2.getScaleY() : 1.0f;
        float width = e89Var2.getWidth();
        if (y89Var.W == null) {
            LinearGradient k0 = y89.k0(false);
            y89Var.W = k0;
            paint4.setShader(k0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient k02 = y89.k0(true);
            y89Var.O = k02;
            paint3.setShader(k02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        i89 i89Var = this.c;
        i89Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((bm.M(12.0f) + i89Var.getHeight()) / scaleY) + f14;
        o14 o14Var = y89Var.y;
        if (o14Var != null) {
            float height2 = (f13 + i89Var.getHeight()) - y89Var.d0;
            paint2 = paint3;
            if (o14Var.L != height2) {
                o14Var.L = height2;
                o14Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        i89Var.getLocationOnScreen(y89Var.j0);
        e89Var2.getLocationOnScreen(y89Var.k0);
        float scaleX = (r0[0] - r4[0]) / e89Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((y89Var.b0 / scaleY) + scaleX, (y89Var.c0 / scaleY) + f14, ((i89Var.getWidth() - y89Var.b0) / scaleY) + scaleX, ((i89Var.getHeight() - y89Var.d0) / f15) + f14);
        paint6.setAlpha(uv7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        y89Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = bm.M(10.0f);
        float f16 = ((y89Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        y89Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, bm.M(200.0f) + e89Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        m99 m99Var3 = y89Var.d;
        float f19 = 90.0f;
        if (m99Var3 != null) {
            y89Var.e0 = y89Var.r - (m99Var3.H0() - bm.M(8.0f));
            float translationY = i89Var.getTranslationY();
            float f20 = y89Var.e0;
            if (translationY != f20) {
                i89Var.setTranslationY(f20);
                i89Var.invalidate();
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
            if (i89Var.getScaleX() != f8) {
                i89Var.setPivotX(i89Var.getWidth() / 2.0f);
                i89Var.setPivotY(i89Var.getHeight() / 2.0f);
                i89Var.setScaleX(f8);
                i89Var.setScaleY(f8);
                i89Var.invalidate();
            }
            if (i89Var.getAlpha() != f7) {
                i89Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (e89Var = y89Var.a0) != null) {
                e89Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = y89Var.L - f12;
        int i2 = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i2 >= e89Var2.getChildCount()) {
                break;
            }
            View childAt = e89Var2.getChildAt(i2);
            if (childAt instanceof d89) {
                d89 d89Var = (d89) childAt;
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
                        f6 = (m99.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f24));
                        f6 = ds1.i(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (d89Var.r != f6) {
                    d89Var.r = f6;
                    d89Var.invalidate();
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
            if (y89Var.g0 == null) {
                y89Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            y89Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(y89Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, e89Var2.getHeight(), paint7);
            e89Var2.invalidate();
        }
        o14 o14Var2 = y89Var.y;
        if (o14Var2 != null) {
            RectF rectF4 = o14Var2.G;
            if (o14Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = o14Var2.E;
            y89Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            e89Var2.getLocationOnScreen(iArr7);
            float scaleX2 = e89Var2.getScaleX() > 0.01f ? e89Var2.getScaleX() : f5;
            float scaleY2 = e89Var2.getScaleY() > 0.01f ? e89Var2.getScaleY() : f5;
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
