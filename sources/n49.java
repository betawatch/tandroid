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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class n49 implements Consumer {
    public final /* synthetic */ t49 a;
    public final /* synthetic */ y39 b;
    public final /* synthetic */ c49 c;

    public /* synthetic */ n49(t49 t49Var, y39 y39Var, c49 c49Var) {
        this.a = t49Var;
        this.b = y39Var;
        this.c = c49Var;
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
        y39 y39Var;
        float z;
        Canvas canvas3 = (Canvas) obj;
        t49 t49Var = this.a;
        float[] fArr = t49Var.W;
        int[] iArr2 = t49Var.Y;
        int[] iArr3 = t49Var.X;
        RectF rectF2 = t49Var.V;
        RectF rectF3 = t49Var.l0;
        Paint paint2 = t49Var.S;
        Paint paint3 = t49Var.N;
        int[] iArr4 = t49Var.Q;
        Paint paint4 = t49Var.k0;
        int[] iArr5 = t49Var.P;
        Paint paint5 = t49Var.U;
        Matrix matrix2 = t49Var.T;
        y39 y39Var2 = this.b;
        if (y39Var2.isVerticalScrollBarEnabled()) {
            y39Var2.setVerticalScrollBarEnabled(false);
        }
        if (t49Var.i0) {
            iArr = iArr2;
        } else {
            iArr = iArr2;
            r49 r49Var = t49Var.h;
            if (r49Var != null) {
                t49Var.i0 = true;
                t49.f0(r49Var);
            }
        }
        if (t49Var.h == null || Float.isNaN(t49Var.O)) {
            return;
        }
        h59 h59Var = t49Var.d;
        float l = h59Var != null ? h59Var.k1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - h59Var.m6) / 150.0f)) - 1.0E-4f : !h59Var.n6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - h59Var.l6) / 470.0f) : 1.0f;
        h59 h59Var2 = t49Var.d;
        boolean z2 = h59Var2 != null && h59Var2.k1 > 0.5f;
        float l2 = h59Var2 != null ? Utilities.l(h59Var2.j1) : 1.0f;
        float f11 = 1.0f - l2;
        boolean z3 = z2;
        float f12 = vp1.f(f11, f11, f11, 1.0f);
        float V0 = z3 ? t49Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f13 = 1.0f - V0;
            max = ((1.0f - ((f13 * f13) * f13)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(y39Var2.getScaleX(), (0.25f * f12) + 0.75f);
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
            t49Var.d.invalidate();
        }
        if (max < f4) {
            y39Var2.postInvalidateOnAnimation();
        }
        if (y39Var2.getScaleX() != max) {
            paint = paint4;
            View view = y39Var2;
            float f14 = 0.0f;
            while (true) {
                f5 = l;
                if (view == null || view == t49Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f14 += view.getTop();
                view = (View) view.getParent();
                l = f5;
            }
            if (Float.isNaN(t49Var.O)) {
                z = y39Var2.getHeight();
                matrix = matrix2;
            } else {
                matrix = matrix2;
                z = loa.z(t49Var.O, f14, y39Var2.getHeight(), 0.0f);
            }
            y39Var2.setPivotX(y39Var2.getWidth() / 2.0f);
            y39Var2.setPivotY(z);
            y39Var2.setScaleX(max);
            y39Var2.setScaleY(max);
        } else {
            f5 = l;
            paint = paint4;
            matrix = matrix2;
        }
        if (y39Var2.getAlpha() != f3) {
            y39Var2.setAlpha(f3);
        }
        y39Var2.getLocationOnScreen(iArr5);
        t49Var.h.getLocationOnScreen(iArr4);
        float f15 = iArr5[1] - iArr4[1];
        float scaleY = y39Var2.getScaleY() > 0.01f ? y39Var2.getScaleY() : 1.0f;
        float width = y39Var2.getWidth();
        if (t49Var.Z == null) {
            LinearGradient q0 = t49.q0(false);
            t49Var.Z = q0;
            paint3.setShader(q0);
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint3.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient q02 = t49.q0(true);
            t49Var.R = q02;
            paint2.setShader(q02);
            paint2.setXfermode(new PorterDuffXfermode(mode));
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        c49 c49Var = this.c;
        c49Var.getLocationOnScreen(iArr5);
        float f16 = iArr5[1] - iArr4[1];
        float f17 = (f16 - f15) / scaleY;
        float M = ((pm.M(12.0f) + c49Var.getHeight()) / scaleY) + f17;
        n04 n04Var = t49Var.y;
        if (n04Var != null) {
            float height = (f16 + c49Var.getHeight()) - t49Var.g0;
            if (n04Var.O != height) {
                n04Var.O = height;
                n04Var.invalidate();
            }
        }
        c49Var.getLocationOnScreen(t49Var.m0);
        y39Var2.getLocationOnScreen(t49Var.n0);
        float scaleX = (r0[0] - r9[0]) / y39Var2.getScaleX();
        rectF3.set((t49Var.e0 / scaleY) + scaleX, (t49Var.f0 / scaleY) + f17, ((c49Var.getWidth() - t49Var.e0) / scaleY) + scaleX, ((c49Var.getHeight() - t49Var.g0) / scaleY) + f17);
        paint5.setAlpha(ws7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
        Matrix matrix3 = matrix;
        matrix3.setScale(1.0f, M - f17);
        matrix3.postTranslate(0.0f, f17);
        t49Var.R.setLocalMatrix(matrix3);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f17, (-f15) / scaleY), width, M, paint2);
        float M2 = pm.M(10.0f);
        float f18 = ((t49Var.O - f15) - M2) / scaleY;
        float f19 = M2 / scaleY;
        matrix3.setScale(1.0f, f19);
        matrix3.postTranslate(0.0f, f18);
        t49Var.Z.setLocalMatrix(matrix3);
        canvas4.drawRect(0.0f, f18, width, Math.max(f19 + f18, pm.M(200.0f) + y39Var2.getHeight()), paint3);
        boolean z4 = f5 < 1.0f && !z3;
        float f20 = z3 ? l2 : f5;
        h59 h59Var3 = t49Var.d;
        float f21 = 90.0f;
        if (h59Var3 != null) {
            t49Var.h0 = t49Var.r - (h59Var3.H0() - pm.M(8.0f));
            float translationY = c49Var.getTranslationY();
            float f22 = t49Var.h0;
            if (translationY != f22) {
                c49Var.setTranslationY(f22);
                c49Var.invalidate();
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
                f10 = vp1.f(max3, 0.15f, max3, 1.0f);
                f9 = 1.0f - max3;
            }
            if (c49Var.getScaleX() != f10) {
                c49Var.setPivotX(c49Var.getWidth() / 2.0f);
                c49Var.setPivotY(c49Var.getHeight() / 2.0f);
                c49Var.setScaleX(f10);
                c49Var.setScaleY(f10);
                c49Var.invalidate();
            }
            if (c49Var.getAlpha() != f9) {
                c49Var.setAlpha(f9);
            }
            if ((f10 != 1.0f || f9 != 1.0f) && (y39Var = t49Var.d0) != null) {
                y39Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f15);
        float f24 = t49Var.O - f15;
        int i = 0;
        float f25 = 0.0f;
        while (true) {
            float f26 = f21;
            if (i >= y39Var2.getChildCount()) {
                break;
            }
            View childAt = y39Var2.getChildAt(i);
            if (childAt instanceof x39) {
                x39 x39Var = (x39) childAt;
                if (f25 == 0.0f) {
                    f25 = childAt.getHeight();
                }
                if (!z4 || f25 <= 0.0f) {
                    f7 = f5;
                    canvas2 = canvas4;
                    f8 = 1.0f;
                } else {
                    float C = os2.C(f24, max4, f25, 1.0f);
                    float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (f5 >= 0.0f) {
                        float S = (h59.S(Math.max(0.0f, Math.min(1.0f, ((f5 * 470.0f) - (Math.max(0.0f, ((f24 - height2) / f25) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        f7 = f5;
                        canvas2 = canvas4;
                        f8 = S;
                    } else {
                        f7 = f5;
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-f7) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f25) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f26));
                        f8 = vp1.f(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (x39Var.r != f8) {
                    x39Var.r = f8;
                    x39Var.invalidate();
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
            float C2 = os2.C(f24, max4, f25, 1.0f);
            if (t49Var.j0 == null) {
                t49Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            t49Var.j0.setLocalMatrix(matrix3);
            Paint paint6 = paint;
            paint6.setShader(t49Var.j0);
            if (paint6.getXfermode() == null) {
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, y39Var2.getHeight(), paint6);
            y39Var2.invalidate();
        }
        n04 n04Var2 = t49Var.y;
        if (n04Var2 != null) {
            RectF rectF4 = n04Var2.J;
            if (n04Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = n04Var2.H;
            t49Var.y.getLocationOnScreen(iArr3);
            int[] iArr6 = iArr;
            y39Var2.getLocationOnScreen(iArr6);
            float scaleX2 = y39Var2.getScaleX() > 0.01f ? y39Var2.getScaleX() : f6;
            float scaleY2 = y39Var2.getScaleY() > 0.01f ? y39Var2.getScaleY() : f6;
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
