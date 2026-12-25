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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class fg9 implements Consumer {
    public final /* synthetic */ ng9 a;
    public final /* synthetic */ sf9 b;
    public final /* synthetic */ wf9 c;

    public /* synthetic */ fg9(ng9 ng9Var, sf9 sf9Var, wf9 wf9Var) {
        this.a = ng9Var;
        this.b = sf9Var;
        this.c = wf9Var;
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
        sf9 sf9Var;
        float z;
        Canvas canvas3 = (Canvas) obj;
        ng9 ng9Var = this.a;
        float[] fArr = ng9Var.W;
        int[] iArr2 = ng9Var.Y;
        int[] iArr3 = ng9Var.X;
        RectF rectF2 = ng9Var.V;
        RectF rectF3 = ng9Var.l0;
        Paint paint2 = ng9Var.S;
        Paint paint3 = ng9Var.N;
        int[] iArr4 = ng9Var.Q;
        Paint paint4 = ng9Var.k0;
        int[] iArr5 = ng9Var.P;
        Paint paint5 = ng9Var.U;
        Matrix matrix2 = ng9Var.T;
        sf9 sf9Var2 = this.b;
        if (sf9Var2.isVerticalScrollBarEnabled()) {
            sf9Var2.setVerticalScrollBarEnabled(false);
        }
        if (ng9Var.i0) {
            iArr = iArr2;
        } else {
            iArr = iArr2;
            lg9 lg9Var = ng9Var.h;
            if (lg9Var != null) {
                ng9Var.i0 = true;
                ng9.h0(lg9Var);
            }
        }
        if (ng9Var.h == null || Float.isNaN(ng9Var.O)) {
            return;
        }
        bh9 bh9Var = ng9Var.d;
        float l = bh9Var != null ? bh9Var.k1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - bh9Var.h6) / 150.0f)) - 1.0E-4f : !bh9Var.i6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - bh9Var.g6) / 470.0f) : 1.0f;
        bh9 bh9Var2 = ng9Var.d;
        boolean z2 = bh9Var2 != null && bh9Var2.k1 > 0.5f;
        float l2 = bh9Var2 != null ? Utilities.l(bh9Var2.j1) : 1.0f;
        float f11 = 1.0f - l2;
        boolean z3 = z2;
        float f12 = bs1.f(f11, f11, f11, 1.0f);
        float V0 = z3 ? ng9Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f13 = 1.0f - V0;
            max = ((1.0f - ((f13 * f13) * f13)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(sf9Var2.getScaleX(), (0.25f * f12) + 0.75f);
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
            ng9Var.d.invalidate();
        }
        if (max < f4) {
            sf9Var2.postInvalidateOnAnimation();
        }
        if (sf9Var2.getScaleX() != max) {
            paint = paint4;
            View view = sf9Var2;
            float f14 = 0.0f;
            while (true) {
                f5 = l;
                if (view == null || view == ng9Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f14 += view.getTop();
                view = (View) view.getParent();
                l = f5;
            }
            if (Float.isNaN(ng9Var.O)) {
                z = sf9Var2.getHeight();
                matrix = matrix2;
            } else {
                matrix = matrix2;
                z = bxb.z(ng9Var.O, f14, sf9Var2.getHeight(), 0.0f);
            }
            sf9Var2.setPivotX(sf9Var2.getWidth() / 2.0f);
            sf9Var2.setPivotY(z);
            sf9Var2.setScaleX(max);
            sf9Var2.setScaleY(max);
        } else {
            f5 = l;
            paint = paint4;
            matrix = matrix2;
        }
        if (sf9Var2.getAlpha() != f3) {
            sf9Var2.setAlpha(f3);
        }
        sf9Var2.getLocationOnScreen(iArr5);
        ng9Var.h.getLocationOnScreen(iArr4);
        float f15 = iArr5[1] - iArr4[1];
        float scaleY = sf9Var2.getScaleY() > 0.01f ? sf9Var2.getScaleY() : 1.0f;
        float width = sf9Var2.getWidth();
        if (ng9Var.Z == null) {
            LinearGradient q0 = ng9.q0(false);
            ng9Var.Z = q0;
            paint3.setShader(q0);
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint3.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient q02 = ng9.q0(true);
            ng9Var.R = q02;
            paint2.setShader(q02);
            paint2.setXfermode(new PorterDuffXfermode(mode));
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        wf9 wf9Var = this.c;
        wf9Var.getLocationOnScreen(iArr5);
        float f16 = iArr5[1] - iArr4[1];
        float f17 = (f16 - f15) / scaleY;
        float M = ((cn.M(12.0f) + wf9Var.getHeight()) / scaleY) + f17;
        o54 o54Var = ng9Var.y;
        if (o54Var != null) {
            float height = (f16 + wf9Var.getHeight()) - ng9Var.g0;
            if (o54Var.O != height) {
                o54Var.O = height;
                o54Var.invalidate();
            }
        }
        wf9Var.getLocationOnScreen(ng9Var.m0);
        sf9Var2.getLocationOnScreen(ng9Var.n0);
        float scaleX = (r0[0] - r9[0]) / sf9Var2.getScaleX();
        rectF3.set((ng9Var.e0 / scaleY) + scaleX, (ng9Var.f0 / scaleY) + f17, ((wf9Var.getWidth() - ng9Var.e0) / scaleY) + scaleX, ((wf9Var.getHeight() - ng9Var.g0) / scaleY) + f17);
        paint5.setAlpha(v28.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
        Matrix matrix3 = matrix;
        matrix3.setScale(1.0f, M - f17);
        matrix3.postTranslate(0.0f, f17);
        ng9Var.R.setLocalMatrix(matrix3);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f17, (-f15) / scaleY), width, M, paint2);
        float M2 = cn.M(10.0f);
        float f18 = ((ng9Var.O - f15) - M2) / scaleY;
        float f19 = M2 / scaleY;
        matrix3.setScale(1.0f, f19);
        matrix3.postTranslate(0.0f, f18);
        ng9Var.Z.setLocalMatrix(matrix3);
        canvas4.drawRect(0.0f, f18, width, Math.max(f19 + f18, cn.M(200.0f) + sf9Var2.getHeight()), paint3);
        boolean z4 = f5 < 1.0f && !z3;
        float f20 = z3 ? l2 : f5;
        bh9 bh9Var3 = ng9Var.d;
        float f21 = 90.0f;
        if (bh9Var3 != null) {
            ng9Var.h0 = ng9Var.r - (bh9Var3.H0() - cn.M(8.0f));
            float translationY = wf9Var.getTranslationY();
            float f22 = ng9Var.h0;
            if (translationY != f22) {
                wf9Var.setTranslationY(f22);
                wf9Var.invalidate();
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
                f10 = bs1.f(max3, 0.15f, max3, 1.0f);
                f9 = 1.0f - max3;
            }
            if (wf9Var.getScaleX() != f10) {
                wf9Var.setPivotX(wf9Var.getWidth() / 2.0f);
                wf9Var.setPivotY(wf9Var.getHeight() / 2.0f);
                wf9Var.setScaleX(f10);
                wf9Var.setScaleY(f10);
                wf9Var.invalidate();
            }
            if (wf9Var.getAlpha() != f9) {
                wf9Var.setAlpha(f9);
            }
            if ((f10 != 1.0f || f9 != 1.0f) && (sf9Var = ng9Var.d0) != null) {
                sf9Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f15);
        float f24 = ng9Var.O - f15;
        int i = 0;
        float f25 = 0.0f;
        while (true) {
            float f26 = f21;
            if (i >= sf9Var2.getChildCount()) {
                break;
            }
            View childAt = sf9Var2.getChildAt(i);
            if (childAt instanceof rf9) {
                rf9 rf9Var = (rf9) childAt;
                if (f25 == 0.0f) {
                    f25 = childAt.getHeight();
                }
                if (!z4 || f25 <= 0.0f) {
                    f7 = f5;
                    canvas2 = canvas4;
                    f8 = 1.0f;
                } else {
                    float C = yw2.C(f24, max4, f25, 1.0f);
                    float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (f5 >= 0.0f) {
                        float S = (bh9.S(Math.max(0.0f, Math.min(1.0f, ((f5 * 470.0f) - (Math.max(0.0f, ((f24 - height2) / f25) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        f7 = f5;
                        canvas2 = canvas4;
                        f8 = S;
                    } else {
                        f7 = f5;
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-f7) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f25) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f26));
                        f8 = bs1.f(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (rf9Var.r != f8) {
                    rf9Var.r = f8;
                    rf9Var.invalidate();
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
            float C2 = yw2.C(f24, max4, f25, 1.0f);
            if (ng9Var.j0 == null) {
                ng9Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            ng9Var.j0.setLocalMatrix(matrix3);
            Paint paint6 = paint;
            paint6.setShader(ng9Var.j0);
            if (paint6.getXfermode() == null) {
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, sf9Var2.getHeight(), paint6);
            sf9Var2.invalidate();
        }
        o54 o54Var2 = ng9Var.y;
        if (o54Var2 != null) {
            RectF rectF4 = o54Var2.J;
            if (o54Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = o54Var2.H;
            ng9Var.y.getLocationOnScreen(iArr3);
            int[] iArr6 = iArr;
            sf9Var2.getLocationOnScreen(iArr6);
            float scaleX2 = sf9Var2.getScaleX() > 0.01f ? sf9Var2.getScaleX() : f6;
            float scaleY2 = sf9Var2.getScaleY() > 0.01f ? sf9Var2.getScaleY() : f6;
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
