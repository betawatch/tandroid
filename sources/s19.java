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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s19 implements Consumer {
    public final /* synthetic */ z19 a;
    public final /* synthetic */ f19 b;
    public final /* synthetic */ j19 c;

    public /* synthetic */ s19(z19 z19Var, f19 f19Var, j19 j19Var) {
        this.a = z19Var;
        this.b = f19Var;
        this.c = j19Var;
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
        f19 f19Var;
        Canvas canvas3 = (Canvas) obj;
        z19 z19Var = this.a;
        float[] fArr = z19Var.T;
        int[] iArr3 = z19Var.V;
        int[] iArr4 = z19Var.U;
        RectF rectF2 = z19Var.S;
        RectF rectF3 = z19Var.i0;
        Paint paint3 = z19Var.P;
        Paint paint4 = z19Var.K;
        int[] iArr5 = z19Var.N;
        Paint paint5 = z19Var.h0;
        int[] iArr6 = z19Var.M;
        Paint paint6 = z19Var.R;
        Matrix matrix = z19Var.Q;
        f19 f19Var2 = this.b;
        if (f19Var2.isVerticalScrollBarEnabled()) {
            f19Var2.setVerticalScrollBarEnabled(false);
        }
        if (z19Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            x19 x19Var = z19Var.h;
            if (x19Var != null) {
                z19Var.f0 = true;
                z19.Y(x19Var);
            }
        }
        if (z19Var.h == null || Float.isNaN(z19Var.L)) {
            return;
        }
        n29 n29Var = z19Var.d;
        float l = n29Var != null ? n29Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - n29Var.e6) / 150.0f)) - 1.0E-4f : !n29Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - n29Var.d6) / 470.0f) : 1.0f;
        n29 n29Var2 = z19Var.d;
        boolean z = n29Var2 != null && n29Var2.h1 > 0.5f;
        float l2 = n29Var2 != null ? Utilities.l(n29Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float v = dp1.v(f9, f9, f9, 1.0f);
        float V0 = z2 ? z19Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(f19Var2.getScaleX(), (0.25f * v) + 0.75f);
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
            z19Var.d.invalidate();
        }
        if (max < f4) {
            f19Var2.postInvalidateOnAnimation();
        }
        if (f19Var2.getScaleX() != max) {
            View view = f19Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == z19Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(z19Var.L) ? f19Var2.getHeight() : Math.max(0.0f, Math.min(f19Var2.getHeight(), z19Var.L - f11));
            f19Var2.setPivotX(f19Var2.getWidth() / 2.0f);
            f19Var2.setPivotY(height);
            f19Var2.setScaleX(max);
            f19Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (f19Var2.getAlpha() != f3) {
            f19Var2.setAlpha(f3);
        }
        f19Var2.getLocationOnScreen(iArr6);
        z19Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = f19Var2.getScaleY() > 0.01f ? f19Var2.getScaleY() : 1.0f;
        float width = f19Var2.getWidth();
        if (z19Var.W == null) {
            LinearGradient h0 = z19.h0(false);
            z19Var.W = h0;
            paint4.setShader(h0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient h02 = z19.h0(true);
            z19Var.O = h02;
            paint3.setShader(h02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        j19 j19Var = this.c;
        j19Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((gl.M(12.0f) + j19Var.getHeight()) / scaleY) + f14;
        wy3 wy3Var = z19Var.y;
        if (wy3Var != null) {
            float height2 = (f13 + j19Var.getHeight()) - z19Var.d0;
            paint2 = paint3;
            if (wy3Var.L != height2) {
                wy3Var.L = height2;
                wy3Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        j19Var.getLocationOnScreen(z19Var.j0);
        f19Var2.getLocationOnScreen(z19Var.k0);
        float scaleX = (r0[0] - r4[0]) / f19Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((z19Var.b0 / scaleY) + scaleX, (z19Var.c0 / scaleY) + f14, ((j19Var.getWidth() - z19Var.b0) / scaleY) + scaleX, ((j19Var.getHeight() - z19Var.d0) / f15) + f14);
        paint6.setAlpha(ep7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        z19Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = gl.M(10.0f);
        float f16 = ((z19Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        z19Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, gl.M(200.0f) + f19Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        n29 n29Var3 = z19Var.d;
        float f19 = 90.0f;
        if (n29Var3 != null) {
            z19Var.e0 = z19Var.r - (n29Var3.H0() - gl.M(8.0f));
            float translationY = j19Var.getTranslationY();
            float f20 = z19Var.e0;
            if (translationY != f20) {
                j19Var.setTranslationY(f20);
                j19Var.invalidate();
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
                f8 = dp1.v(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (j19Var.getScaleX() != f8) {
                j19Var.setPivotX(j19Var.getWidth() / 2.0f);
                j19Var.setPivotY(j19Var.getHeight() / 2.0f);
                j19Var.setScaleX(f8);
                j19Var.setScaleY(f8);
                j19Var.invalidate();
            }
            if (j19Var.getAlpha() != f7) {
                j19Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (f19Var = z19Var.a0) != null) {
                f19Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = z19Var.L - f12;
        int i = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i >= f19Var2.getChildCount()) {
                break;
            }
            View childAt = f19Var2.getChildAt(i);
            if (childAt instanceof e19) {
                e19 e19Var = (e19) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float f25 = dp1.f(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (n29.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / f25))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, f25 - 1.0f)))) / f24));
                        f6 = dp1.v(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (e19Var.r != f6) {
                    e19Var.r = f6;
                    e19Var.invalidate();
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
            float f26 = dp1.f(f22, max4, f23, 1.0f);
            if (z19Var.g0 == null) {
                z19Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            z19Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(z19Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, f19Var2.getHeight(), paint7);
            f19Var2.invalidate();
        }
        wy3 wy3Var2 = z19Var.y;
        if (wy3Var2 != null) {
            RectF rectF4 = wy3Var2.G;
            if (wy3Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = wy3Var2.E;
            z19Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            f19Var2.getLocationOnScreen(iArr7);
            float scaleX2 = f19Var2.getScaleX() > 0.01f ? f19Var2.getScaleX() : f5;
            float scaleY2 = f19Var2.getScaleY() > 0.01f ? f19Var2.getScaleY() : f5;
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
