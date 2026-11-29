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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a29 implements Consumer {
    public final /* synthetic */ i29 a;
    public final /* synthetic */ n19 b;
    public final /* synthetic */ r19 c;

    public /* synthetic */ a29(i29 i29Var, n19 n19Var, r19 r19Var) {
        this.a = i29Var;
        this.b = n19Var;
        this.c = r19Var;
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
        n19 n19Var;
        Canvas canvas3 = (Canvas) obj;
        i29 i29Var = this.a;
        float[] fArr = i29Var.T;
        int[] iArr3 = i29Var.V;
        int[] iArr4 = i29Var.U;
        RectF rectF2 = i29Var.S;
        RectF rectF3 = i29Var.i0;
        Paint paint3 = i29Var.P;
        Paint paint4 = i29Var.K;
        int[] iArr5 = i29Var.N;
        Paint paint5 = i29Var.h0;
        int[] iArr6 = i29Var.M;
        Paint paint6 = i29Var.R;
        Matrix matrix = i29Var.Q;
        n19 n19Var2 = this.b;
        if (n19Var2.isVerticalScrollBarEnabled()) {
            n19Var2.setVerticalScrollBarEnabled(false);
        }
        if (i29Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            g29 g29Var = i29Var.h;
            if (g29Var != null) {
                i29Var.f0 = true;
                i29.a0(g29Var);
            }
        }
        if (i29Var.h == null || Float.isNaN(i29Var.L)) {
            return;
        }
        w29 w29Var = i29Var.d;
        float l = w29Var != null ? w29Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - w29Var.e6) / 150.0f)) - 1.0E-4f : !w29Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - w29Var.d6) / 470.0f) : 1.0f;
        w29 w29Var2 = i29Var.d;
        boolean z = w29Var2 != null && w29Var2.h1 > 0.5f;
        float l2 = w29Var2 != null ? Utilities.l(w29Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float v = bq1.v(f9, f9, f9, 1.0f);
        float V0 = z2 ? i29Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(n19Var2.getScaleX(), (0.25f * v) + 0.75f);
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
            i29Var.d.invalidate();
        }
        if (max < f4) {
            n19Var2.postInvalidateOnAnimation();
        }
        if (n19Var2.getScaleX() != max) {
            View view = n19Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == i29Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(i29Var.L) ? n19Var2.getHeight() : Math.max(0.0f, Math.min(n19Var2.getHeight(), i29Var.L - f11));
            n19Var2.setPivotX(n19Var2.getWidth() / 2.0f);
            n19Var2.setPivotY(height);
            n19Var2.setScaleX(max);
            n19Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (n19Var2.getAlpha() != f3) {
            n19Var2.setAlpha(f3);
        }
        n19Var2.getLocationOnScreen(iArr6);
        i29Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = n19Var2.getScaleY() > 0.01f ? n19Var2.getScaleY() : 1.0f;
        float width = n19Var2.getWidth();
        if (i29Var.W == null) {
            LinearGradient j0 = i29.j0(false);
            i29Var.W = j0;
            paint4.setShader(j0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient j02 = i29.j0(true);
            i29Var.O = j02;
            paint3.setShader(j02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        r19 r19Var = this.c;
        r19Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float L = ((hm.L(12.0f) + r19Var.getHeight()) / scaleY) + f14;
        sz3 sz3Var = i29Var.y;
        if (sz3Var != null) {
            float height2 = (f13 + r19Var.getHeight()) - i29Var.d0;
            paint2 = paint3;
            if (sz3Var.L != height2) {
                sz3Var.L = height2;
                sz3Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        r19Var.getLocationOnScreen(i29Var.j0);
        n19Var2.getLocationOnScreen(i29Var.k0);
        float scaleX = (r0[0] - r4[0]) / n19Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((i29Var.b0 / scaleY) + scaleX, (i29Var.c0 / scaleY) + f14, ((r19Var.getWidth() - i29Var.b0) / scaleY) + scaleX, ((r19Var.getHeight() - i29Var.d0) / f15) + f14);
        paint6.setAlpha(op7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, L - f14);
        matrix.postTranslate(0.0f, f14);
        i29Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, L, paint2);
        float L2 = hm.L(10.0f);
        float f16 = ((i29Var.L - f12) - L2) / f15;
        float f17 = L2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        i29Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, hm.L(200.0f) + n19Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        w29 w29Var3 = i29Var.d;
        float f19 = 90.0f;
        if (w29Var3 != null) {
            i29Var.e0 = i29Var.r - (w29Var3.H0() - hm.L(8.0f));
            float translationY = r19Var.getTranslationY();
            float f20 = i29Var.e0;
            if (translationY != f20) {
                r19Var.setTranslationY(f20);
                r19Var.invalidate();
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
                f8 = bq1.v(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (r19Var.getScaleX() != f8) {
                r19Var.setPivotX(r19Var.getWidth() / 2.0f);
                r19Var.setPivotY(r19Var.getHeight() / 2.0f);
                r19Var.setScaleX(f8);
                r19Var.setScaleY(f8);
                r19Var.invalidate();
            }
            if (r19Var.getAlpha() != f7) {
                r19Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (n19Var = i29Var.a0) != null) {
                n19Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = i29Var.L - f12;
        int i = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i >= n19Var2.getChildCount()) {
                break;
            }
            View childAt = n19Var2.getChildAt(i);
            if (childAt instanceof m19) {
                m19 m19Var = (m19) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float f25 = bq1.f(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (w29.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / f25))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, f25 - 1.0f)))) / f24));
                        f6 = bq1.v(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (m19Var.r != f6) {
                    m19Var.r = f6;
                    m19Var.invalidate();
                }
            } else {
                canvas2 = canvas4;
            }
            i++;
            f19 = f24;
            canvas4 = canvas2;
        }
        Canvas canvas5 = canvas4;
        if (!z3 || f23 <= 0.0f) {
            canvas = canvas5;
            f5 = 1.0f;
        } else {
            float f26 = bq1.f(f22, max4, f23, 1.0f);
            if (i29Var.g0 == null) {
                i29Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
            }
            if (l >= 0.0f) {
                float max6 = f22 - (Math.max(-1.0f, ((l * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / f26)) * f23);
                f5 = 1.0f;
                matrix.setScale(1.0f, f23);
                matrix.postTranslate(0.0f, max6 - (f23 / 2.0f));
            } else {
                f5 = 1.0f;
                float max7 = (Math.max(-1.0f, (((-l) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, f26 - 1.0f))) * f23) + max4;
                matrix.setScale(1.0f, f23);
                matrix.postTranslate(0.0f, max7 - (f23 / 2.0f));
            }
            i29Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(i29Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, n19Var2.getHeight(), paint7);
            n19Var2.invalidate();
        }
        sz3 sz3Var2 = i29Var.y;
        if (sz3Var2 != null) {
            RectF rectF4 = sz3Var2.G;
            if (sz3Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = sz3Var2.E;
            i29Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            n19Var2.getLocationOnScreen(iArr7);
            float scaleX2 = n19Var2.getScaleX() > 0.01f ? n19Var2.getScaleX() : f5;
            float scaleY2 = n19Var2.getScaleY() > 0.01f ? n19Var2.getScaleY() : f5;
            float f27 = iArr4[0] - iArr7[0];
            float f28 = iArr4[1] - iArr7[1];
            rectF5.set((rectF5.left + f27) / scaleX2, (rectF5.top + f28) / scaleY2, (rectF5.right + f27) / scaleX2, (rectF5.bottom + f28) / scaleY2);
            fArr[0] = fArr[0] / scaleY2;
            paint6.setAlpha((int) (fArr[1] * 255.0f));
            float f29 = fArr[0];
            canvas.drawRoundRect(rectF5, f29, f29, paint6);
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
