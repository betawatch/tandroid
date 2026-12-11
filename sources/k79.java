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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class k79 implements Consumer {
    public final /* synthetic */ r79 a;
    public final /* synthetic */ x69 b;
    public final /* synthetic */ b79 c;

    public /* synthetic */ k79(r79 r79Var, x69 x69Var, b79 b79Var) {
        this.a = r79Var;
        this.b = x69Var;
        this.c = b79Var;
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
        x69 x69Var;
        Canvas canvas3 = (Canvas) obj;
        r79 r79Var = this.a;
        float[] fArr = r79Var.T;
        int[] iArr3 = r79Var.V;
        int[] iArr4 = r79Var.U;
        RectF rectF2 = r79Var.S;
        RectF rectF3 = r79Var.i0;
        Paint paint3 = r79Var.P;
        Paint paint4 = r79Var.K;
        int[] iArr5 = r79Var.N;
        Paint paint5 = r79Var.h0;
        int[] iArr6 = r79Var.M;
        Paint paint6 = r79Var.R;
        Matrix matrix = r79Var.Q;
        x69 x69Var2 = this.b;
        if (x69Var2.isVerticalScrollBarEnabled()) {
            x69Var2.setVerticalScrollBarEnabled(false);
        }
        if (r79Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            o79 o79Var = r79Var.h;
            if (o79Var != null) {
                r79Var.f0 = true;
                r79.b0(o79Var);
            }
        }
        if (r79Var.h == null || Float.isNaN(r79Var.L)) {
            return;
        }
        f89 f89Var = r79Var.d;
        float l = f89Var != null ? f89Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - f89Var.e6) / 150.0f)) - 1.0E-4f : !f89Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - f89Var.d6) / 470.0f) : 1.0f;
        f89 f89Var2 = r79Var.d;
        boolean z = f89Var2 != null && f89Var2.h1 > 0.5f;
        float l2 = f89Var2 != null ? Utilities.l(f89Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float h = kq1.h(f9, f9, f9, 1.0f);
        float V0 = z2 ? r79Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(x69Var2.getScaleX(), (0.25f * h) + 0.75f);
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
            r79Var.d.invalidate();
        }
        if (max < f4) {
            x69Var2.postInvalidateOnAnimation();
        }
        if (x69Var2.getScaleX() != max) {
            View view = x69Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == r79Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(r79Var.L) ? x69Var2.getHeight() : Math.max(0.0f, Math.min(x69Var2.getHeight(), r79Var.L - f11));
            x69Var2.setPivotX(x69Var2.getWidth() / 2.0f);
            x69Var2.setPivotY(height);
            x69Var2.setScaleX(max);
            x69Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (x69Var2.getAlpha() != f3) {
            x69Var2.setAlpha(f3);
        }
        x69Var2.getLocationOnScreen(iArr6);
        r79Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = x69Var2.getScaleY() > 0.01f ? x69Var2.getScaleY() : 1.0f;
        float width = x69Var2.getWidth();
        if (r79Var.W == null) {
            LinearGradient k0 = r79.k0(false);
            r79Var.W = k0;
            paint4.setShader(k0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient k02 = r79.k0(true);
            r79Var.O = k02;
            paint3.setShader(k02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        b79 b79Var = this.c;
        b79Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((am.M(12.0f) + b79Var.getHeight()) / scaleY) + f14;
        y04 y04Var = r79Var.y;
        if (y04Var != null) {
            float height2 = (f13 + b79Var.getHeight()) - r79Var.d0;
            paint2 = paint3;
            if (y04Var.L != height2) {
                y04Var.L = height2;
                y04Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        b79Var.getLocationOnScreen(r79Var.j0);
        x69Var2.getLocationOnScreen(r79Var.k0);
        float scaleX = (r0[0] - r4[0]) / x69Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((r79Var.b0 / scaleY) + scaleX, (r79Var.c0 / scaleY) + f14, ((b79Var.getWidth() - r79Var.b0) / scaleY) + scaleX, ((b79Var.getHeight() - r79Var.d0) / f15) + f14);
        paint6.setAlpha(ru7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        r79Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = am.M(10.0f);
        float f16 = ((r79Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        r79Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, am.M(200.0f) + x69Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        f89 f89Var3 = r79Var.d;
        float f19 = 90.0f;
        if (f89Var3 != null) {
            r79Var.e0 = r79Var.r - (f89Var3.H0() - am.M(8.0f));
            float translationY = b79Var.getTranslationY();
            float f20 = r79Var.e0;
            if (translationY != f20) {
                b79Var.setTranslationY(f20);
                b79Var.invalidate();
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
                f8 = kq1.h(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (b79Var.getScaleX() != f8) {
                b79Var.setPivotX(b79Var.getWidth() / 2.0f);
                b79Var.setPivotY(b79Var.getHeight() / 2.0f);
                b79Var.setScaleX(f8);
                b79Var.setScaleY(f8);
                b79Var.invalidate();
            }
            if (b79Var.getAlpha() != f7) {
                b79Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (x69Var = r79Var.a0) != null) {
                x69Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = r79Var.L - f12;
        int i = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i >= x69Var2.getChildCount()) {
                break;
            }
            View childAt = x69Var2.getChildAt(i);
            if (childAt instanceof w69) {
                w69 w69Var = (w69) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float B = ku2.B(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (f89.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f24));
                        f6 = kq1.h(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (w69Var.r != f6) {
                    w69Var.r = f6;
                    w69Var.invalidate();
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
            float B2 = ku2.B(f22, max4, f23, 1.0f);
            if (r79Var.g0 == null) {
                r79Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            r79Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(r79Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, x69Var2.getHeight(), paint7);
            x69Var2.invalidate();
        }
        y04 y04Var2 = r79Var.y;
        if (y04Var2 != null) {
            RectF rectF4 = y04Var2.G;
            if (y04Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = y04Var2.E;
            r79Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            x69Var2.getLocationOnScreen(iArr7);
            float scaleX2 = x69Var2.getScaleX() > 0.01f ? x69Var2.getScaleX() : f5;
            float scaleY2 = x69Var2.getScaleY() > 0.01f ? x69Var2.getScaleY() : f5;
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
