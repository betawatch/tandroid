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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bh9 implements Consumer {
    public final /* synthetic */ hh9 a;
    public final /* synthetic */ ng9 b;
    public final /* synthetic */ rg9 c;

    public /* synthetic */ bh9(hh9 hh9Var, ng9 ng9Var, rg9 rg9Var) {
        this.a = hh9Var;
        this.b = ng9Var;
        this.c = rg9Var;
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
        float f5;
        Paint paint;
        Matrix matrix;
        Canvas canvas;
        float f6;
        float f7;
        Canvas canvas2;
        float f8;
        float f9;
        float f10;
        ng9 ng9Var;
        float z;
        Canvas canvas3 = (Canvas) obj;
        hh9 hh9Var = this.a;
        float[] fArr = hh9Var.W;
        int[] iArr2 = hh9Var.Y;
        int[] iArr3 = hh9Var.X;
        RectF rectF2 = hh9Var.V;
        RectF rectF3 = hh9Var.l0;
        Paint paint2 = hh9Var.S;
        Paint paint3 = hh9Var.N;
        int[] iArr4 = hh9Var.Q;
        Paint paint4 = hh9Var.k0;
        int[] iArr5 = hh9Var.P;
        Paint paint5 = hh9Var.U;
        Matrix matrix2 = hh9Var.T;
        ng9 ng9Var2 = this.b;
        if (ng9Var2.isVerticalScrollBarEnabled()) {
            ng9Var2.setVerticalScrollBarEnabled(false);
        }
        if (hh9Var.i0) {
            iArr = iArr2;
        } else {
            iArr = iArr2;
            fh9 fh9Var = hh9Var.h;
            if (fh9Var != null) {
                hh9Var.i0 = true;
                hh9.i0(fh9Var);
            }
        }
        if (hh9Var.h == null || Float.isNaN(hh9Var.O)) {
            return;
        }
        vh9 vh9Var = hh9Var.d;
        float l = vh9Var != null ? vh9Var.k1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - vh9Var.h6) / 150.0f)) - 1.0E-4f : !vh9Var.i6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - vh9Var.g6) / 470.0f) : 1.0f;
        vh9 vh9Var2 = hh9Var.d;
        boolean z2 = vh9Var2 != null && vh9Var2.k1 > 0.5f;
        float l2 = vh9Var2 != null ? Utilities.l(vh9Var2.j1) : 1.0f;
        float f11 = 1.0f - l2;
        boolean z3 = z2;
        float f12 = xr1.f(f11, f11, f11, 1.0f);
        float V0 = z3 ? hh9Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f13 = 1.0f - V0;
            max = ((1.0f - ((f13 * f13) * f13)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(ng9Var2.getScaleX(), (0.25f * f12) + 0.75f);
        }
        if (z3) {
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
            hh9Var.d.invalidate();
        }
        if (max < f4) {
            ng9Var2.postInvalidateOnAnimation();
        }
        if (ng9Var2.getScaleX() != max) {
            paint = paint4;
            View view = ng9Var2;
            float f14 = 0.0f;
            while (true) {
                f5 = l;
                if (view == null || view == hh9Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f14 += view.getTop();
                view = (View) view.getParent();
                l = f5;
            }
            if (Float.isNaN(hh9Var.O)) {
                z = ng9Var2.getHeight();
                matrix = matrix2;
            } else {
                matrix = matrix2;
                z = ayb.z(hh9Var.O, f14, ng9Var2.getHeight(), 0.0f);
            }
            ng9Var2.setPivotX(ng9Var2.getWidth() / 2.0f);
            ng9Var2.setPivotY(z);
            ng9Var2.setScaleX(max);
            ng9Var2.setScaleY(max);
        } else {
            f5 = l;
            paint = paint4;
            matrix = matrix2;
        }
        if (ng9Var2.getAlpha() != f3) {
            ng9Var2.setAlpha(f3);
        }
        ng9Var2.getLocationOnScreen(iArr5);
        hh9Var.h.getLocationOnScreen(iArr4);
        float f15 = iArr5[1] - iArr4[1];
        float scaleY = ng9Var2.getScaleY() > 0.01f ? ng9Var2.getScaleY() : 1.0f;
        float width = ng9Var2.getWidth();
        if (hh9Var.Z == null) {
            LinearGradient r0 = hh9.r0(false);
            hh9Var.Z = r0;
            paint3.setShader(r0);
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint3.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient r02 = hh9.r0(true);
            hh9Var.R = r02;
            paint2.setShader(r02);
            paint2.setXfermode(new PorterDuffXfermode(mode));
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        rg9 rg9Var = this.c;
        rg9Var.getLocationOnScreen(iArr5);
        float f16 = iArr5[1] - iArr4[1];
        float f17 = (f16 - f15) / scaleY;
        float M = ((an.M(12.0f) + rg9Var.getHeight()) / scaleY) + f17;
        k54 k54Var = hh9Var.y;
        if (k54Var != null) {
            float height = (f16 + rg9Var.getHeight()) - hh9Var.g0;
            if (k54Var.O != height) {
                k54Var.O = height;
                k54Var.invalidate();
            }
        }
        rg9Var.getLocationOnScreen(hh9Var.m0);
        ng9Var2.getLocationOnScreen(hh9Var.n0);
        float scaleX = (r0[0] - r9[0]) / ng9Var2.getScaleX();
        rectF3.set((hh9Var.e0 / scaleY) + scaleX, (hh9Var.f0 / scaleY) + f17, ((rg9Var.getWidth() - hh9Var.e0) / scaleY) + scaleX, ((rg9Var.getHeight() - hh9Var.g0) / scaleY) + f17);
        paint5.setAlpha(e38.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
        Matrix matrix3 = matrix;
        matrix3.setScale(1.0f, M - f17);
        matrix3.postTranslate(0.0f, f17);
        hh9Var.R.setLocalMatrix(matrix3);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f17, (-f15) / scaleY), width, M, paint2);
        float M2 = an.M(10.0f);
        float f18 = ((hh9Var.O - f15) - M2) / scaleY;
        float f19 = M2 / scaleY;
        matrix3.setScale(1.0f, f19);
        matrix3.postTranslate(0.0f, f18);
        hh9Var.Z.setLocalMatrix(matrix3);
        canvas4.drawRect(0.0f, f18, width, Math.max(f19 + f18, an.M(200.0f) + ng9Var2.getHeight()), paint3);
        boolean z4 = f5 < 1.0f && !z3;
        float f20 = z3 ? l2 : f5;
        vh9 vh9Var3 = hh9Var.d;
        float f21 = 90.0f;
        if (vh9Var3 != null) {
            hh9Var.h0 = hh9Var.r - (vh9Var3.H0() - an.M(8.0f));
            float translationY = rg9Var.getTranslationY();
            float f22 = hh9Var.h0;
            if (translationY != f22) {
                rg9Var.setTranslationY(f22);
                rg9Var.invalidate();
            }
            if (f20 >= 1.0f) {
                f9 = 1.0f;
                f10 = 1.0f;
            } else if (f20 >= 0.0f) {
                float max2 = Math.max(0.0f, Math.min(1.0f, f20));
                float f23 = 1.0f - max2;
                f9 = Math.min(1.0f, max2 / 0.35f);
                f10 = ((1.0f - ((f23 * f23) * f23)) * 0.15f) + 0.85f;
            } else {
                float max3 = Math.max(0.0f, Math.min(1.0f, ((-f20) * 150.0f) / 90.0f));
                f10 = xr1.f(max3, 0.15f, max3, 1.0f);
                f9 = 1.0f - max3;
            }
            if (rg9Var.getScaleX() != f10) {
                rg9Var.setPivotX(rg9Var.getWidth() / 2.0f);
                rg9Var.setPivotY(rg9Var.getHeight() / 2.0f);
                rg9Var.setScaleX(f10);
                rg9Var.setScaleY(f10);
                rg9Var.invalidate();
            }
            if (rg9Var.getAlpha() != f9) {
                rg9Var.setAlpha(f9);
            }
            if ((f10 != 1.0f || f9 != 1.0f) && (ng9Var = hh9Var.d0) != null) {
                ng9Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f15);
        float f24 = hh9Var.O - f15;
        int i = 0;
        float f25 = 0.0f;
        while (true) {
            float f26 = f21;
            if (i >= ng9Var2.getChildCount()) {
                break;
            }
            View childAt = ng9Var2.getChildAt(i);
            if (childAt instanceof mg9) {
                mg9 mg9Var = (mg9) childAt;
                if (f25 == 0.0f) {
                    f25 = childAt.getHeight();
                }
                if (!z4 || f25 <= 0.0f) {
                    f7 = f5;
                    canvas2 = canvas4;
                    f8 = 1.0f;
                } else {
                    float C = sw2.C(f24, max4, f25, 1.0f);
                    float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (f5 >= 0.0f) {
                        float S = (vh9.S(Math.max(0.0f, Math.min(1.0f, ((f5 * 470.0f) - (Math.max(0.0f, ((f24 - height2) / f25) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        f7 = f5;
                        canvas2 = canvas4;
                        f8 = S;
                    } else {
                        f7 = f5;
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-f7) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f25) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f26));
                        f8 = xr1.f(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (mg9Var.r != f8) {
                    mg9Var.r = f8;
                    mg9Var.invalidate();
                }
            } else {
                f7 = f5;
                canvas2 = canvas4;
            }
            i++;
            f21 = f26;
            canvas4 = canvas2;
            f5 = f7;
        }
        float f27 = f5;
        Canvas canvas5 = canvas4;
        if (!z4 || f25 <= 0.0f) {
            canvas = canvas5;
            f6 = 1.0f;
        } else {
            float C2 = sw2.C(f24, max4, f25, 1.0f);
            if (hh9Var.j0 == null) {
                hh9Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
            }
            if (f27 >= 0.0f) {
                float max6 = f24 - (Math.max(-1.0f, ((f27 * 470.0f) - 38.5f) / Math.min(45.0f, 250.0f / C2)) * f25);
                f6 = 1.0f;
                matrix3.setScale(1.0f, f25);
                matrix3.postTranslate(0.0f, max6 - (f25 / 2.0f));
            } else {
                f6 = 1.0f;
                float max7 = (Math.max(-1.0f, (((-f27) * 150.0f) - 76.5f) / Math.min(25.0f, 60.0f / Math.max(1.0f, C2 - 1.0f))) * f25) + max4;
                matrix3.setScale(1.0f, f25);
                matrix3.postTranslate(0.0f, max7 - (f25 / 2.0f));
            }
            hh9Var.j0.setLocalMatrix(matrix3);
            Paint paint6 = paint;
            paint6.setShader(hh9Var.j0);
            if (paint6.getXfermode() == null) {
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, ng9Var2.getHeight(), paint6);
            ng9Var2.invalidate();
        }
        k54 k54Var2 = hh9Var.y;
        if (k54Var2 != null) {
            RectF rectF4 = k54Var2.J;
            if (k54Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = k54Var2.H;
            hh9Var.y.getLocationOnScreen(iArr3);
            int[] iArr6 = iArr;
            ng9Var2.getLocationOnScreen(iArr6);
            float scaleX2 = ng9Var2.getScaleX() > 0.01f ? ng9Var2.getScaleX() : f6;
            float scaleY2 = ng9Var2.getScaleY() > 0.01f ? ng9Var2.getScaleY() : f6;
            float f28 = iArr3[0] - iArr6[0];
            float f29 = iArr3[1] - iArr6[1];
            rectF5.set((rectF5.left + f28) / scaleX2, (rectF5.top + f29) / scaleY2, (rectF5.right + f28) / scaleX2, (rectF5.bottom + f29) / scaleY2);
            fArr[0] = fArr[0] / scaleY2;
            paint5.setAlpha((int) (fArr[1] * 255.0f));
            float f30 = fArr[0];
            canvas.drawRoundRect(rectF5, f30, f30, paint5);
        }
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
