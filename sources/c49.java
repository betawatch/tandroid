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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c49 implements Consumer {
    public final /* synthetic */ j49 a;
    public final /* synthetic */ p39 b;
    public final /* synthetic */ t39 c;

    public /* synthetic */ c49(j49 j49Var, p39 p39Var, t39 t39Var) {
        this.a = j49Var;
        this.b = p39Var;
        this.c = t39Var;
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
        p39 p39Var;
        Canvas canvas3 = (Canvas) obj;
        j49 j49Var = this.a;
        float[] fArr = j49Var.T;
        int[] iArr3 = j49Var.V;
        int[] iArr4 = j49Var.U;
        RectF rectF2 = j49Var.S;
        RectF rectF3 = j49Var.i0;
        Paint paint3 = j49Var.P;
        Paint paint4 = j49Var.K;
        int[] iArr5 = j49Var.N;
        Paint paint5 = j49Var.h0;
        int[] iArr6 = j49Var.M;
        Paint paint6 = j49Var.R;
        Matrix matrix = j49Var.Q;
        p39 p39Var2 = this.b;
        if (p39Var2.isVerticalScrollBarEnabled()) {
            p39Var2.setVerticalScrollBarEnabled(false);
        }
        if (j49Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            h49 h49Var = j49Var.h;
            if (h49Var != null) {
                j49Var.f0 = true;
                j49.Z(h49Var);
            }
        }
        if (j49Var.h == null || Float.isNaN(j49Var.L)) {
            return;
        }
        x49 x49Var = j49Var.d;
        float l = x49Var != null ? x49Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - x49Var.e6) / 150.0f)) - 1.0E-4f : !x49Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - x49Var.d6) / 470.0f) : 1.0f;
        x49 x49Var2 = j49Var.d;
        boolean z = x49Var2 != null && x49Var2.h1 > 0.5f;
        float l2 = x49Var2 != null ? Utilities.l(x49Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float v = pp1.v(f9, f9, f9, 1.0f);
        float V0 = z2 ? j49Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(p39Var2.getScaleX(), (0.25f * v) + 0.75f);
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
            j49Var.d.invalidate();
        }
        if (max < f4) {
            p39Var2.postInvalidateOnAnimation();
        }
        if (p39Var2.getScaleX() != max) {
            View view = p39Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == j49Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(j49Var.L) ? p39Var2.getHeight() : Math.max(0.0f, Math.min(p39Var2.getHeight(), j49Var.L - f11));
            p39Var2.setPivotX(p39Var2.getWidth() / 2.0f);
            p39Var2.setPivotY(height);
            p39Var2.setScaleX(max);
            p39Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (p39Var2.getAlpha() != f3) {
            p39Var2.setAlpha(f3);
        }
        p39Var2.getLocationOnScreen(iArr6);
        j49Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = p39Var2.getScaleY() > 0.01f ? p39Var2.getScaleY() : 1.0f;
        float width = p39Var2.getWidth();
        if (j49Var.W == null) {
            LinearGradient i0 = j49.i0(false);
            j49Var.W = i0;
            paint4.setShader(i0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient i02 = j49.i0(true);
            j49Var.O = i02;
            paint3.setShader(i02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        t39 t39Var = this.c;
        t39Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((gl.M(12.0f) + t39Var.getHeight()) / scaleY) + f14;
        wz3 wz3Var = j49Var.y;
        if (wz3Var != null) {
            float height2 = (f13 + t39Var.getHeight()) - j49Var.d0;
            paint2 = paint3;
            if (wz3Var.L != height2) {
                wz3Var.L = height2;
                wz3Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        t39Var.getLocationOnScreen(j49Var.j0);
        p39Var2.getLocationOnScreen(j49Var.k0);
        float scaleX = (r0[0] - r4[0]) / p39Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((j49Var.b0 / scaleY) + scaleX, (j49Var.c0 / scaleY) + f14, ((t39Var.getWidth() - j49Var.b0) / scaleY) + scaleX, ((t39Var.getHeight() - j49Var.d0) / f15) + f14);
        paint6.setAlpha(nr7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        j49Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = gl.M(10.0f);
        float f16 = ((j49Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        j49Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, gl.M(200.0f) + p39Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        x49 x49Var3 = j49Var.d;
        float f19 = 90.0f;
        if (x49Var3 != null) {
            j49Var.e0 = j49Var.r - (x49Var3.H0() - gl.M(8.0f));
            float translationY = t39Var.getTranslationY();
            float f20 = j49Var.e0;
            if (translationY != f20) {
                t39Var.setTranslationY(f20);
                t39Var.invalidate();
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
                f8 = pp1.v(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (t39Var.getScaleX() != f8) {
                t39Var.setPivotX(t39Var.getWidth() / 2.0f);
                t39Var.setPivotY(t39Var.getHeight() / 2.0f);
                t39Var.setScaleX(f8);
                t39Var.setScaleY(f8);
                t39Var.invalidate();
            }
            if (t39Var.getAlpha() != f7) {
                t39Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (p39Var = j49Var.a0) != null) {
                p39Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = j49Var.L - f12;
        int i = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i >= p39Var2.getChildCount()) {
                break;
            }
            View childAt = p39Var2.getChildAt(i);
            if (childAt instanceof o39) {
                o39 o39Var = (o39) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float f25 = pp1.f(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (x49.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / f25))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, f25 - 1.0f)))) / f24));
                        f6 = pp1.v(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (o39Var.r != f6) {
                    o39Var.r = f6;
                    o39Var.invalidate();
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
            float f26 = pp1.f(f22, max4, f23, 1.0f);
            if (j49Var.g0 == null) {
                j49Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            j49Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(j49Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, p39Var2.getHeight(), paint7);
            p39Var2.invalidate();
        }
        wz3 wz3Var2 = j49Var.y;
        if (wz3Var2 != null) {
            RectF rectF4 = wz3Var2.G;
            if (wz3Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = wz3Var2.E;
            j49Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            p39Var2.getLocationOnScreen(iArr7);
            float scaleX2 = p39Var2.getScaleX() > 0.01f ? p39Var2.getScaleX() : f5;
            float scaleY2 = p39Var2.getScaleY() > 0.01f ? p39Var2.getScaleY() : f5;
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
