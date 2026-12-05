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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f69 implements Consumer {
    public final /* synthetic */ l69 a;
    public final /* synthetic */ r59 b;
    public final /* synthetic */ v59 c;

    public /* synthetic */ f69(l69 l69Var, r59 r59Var, v59 v59Var) {
        this.a = l69Var;
        this.b = r59Var;
        this.c = v59Var;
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
        r59 r59Var;
        Canvas canvas3 = (Canvas) obj;
        l69 l69Var = this.a;
        float[] fArr = l69Var.T;
        int[] iArr3 = l69Var.V;
        int[] iArr4 = l69Var.U;
        RectF rectF2 = l69Var.S;
        RectF rectF3 = l69Var.i0;
        Paint paint3 = l69Var.P;
        Paint paint4 = l69Var.K;
        int[] iArr5 = l69Var.N;
        Paint paint5 = l69Var.h0;
        int[] iArr6 = l69Var.M;
        Paint paint6 = l69Var.R;
        Matrix matrix = l69Var.Q;
        r59 r59Var2 = this.b;
        if (r59Var2.isVerticalScrollBarEnabled()) {
            r59Var2.setVerticalScrollBarEnabled(false);
        }
        if (l69Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            j69 j69Var = l69Var.h;
            if (j69Var != null) {
                l69Var.f0 = true;
                l69.a0(j69Var);
            }
        }
        if (l69Var.h == null || Float.isNaN(l69Var.L)) {
            return;
        }
        z69 z69Var = l69Var.d;
        float l = z69Var != null ? z69Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - z69Var.e6) / 150.0f)) - 1.0E-4f : !z69Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - z69Var.d6) / 470.0f) : 1.0f;
        z69 z69Var2 = l69Var.d;
        boolean z = z69Var2 != null && z69Var2.h1 > 0.5f;
        float l2 = z69Var2 != null ? Utilities.l(z69Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float g = cq1.g(f9, f9, f9, 1.0f);
        float V0 = z2 ? l69Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(r59Var2.getScaleX(), (0.25f * g) + 0.75f);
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
            l69Var.d.invalidate();
        }
        if (max < f4) {
            r59Var2.postInvalidateOnAnimation();
        }
        if (r59Var2.getScaleX() != max) {
            View view = r59Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == l69Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(l69Var.L) ? r59Var2.getHeight() : Math.max(0.0f, Math.min(r59Var2.getHeight(), l69Var.L - f11));
            r59Var2.setPivotX(r59Var2.getWidth() / 2.0f);
            r59Var2.setPivotY(height);
            r59Var2.setScaleX(max);
            r59Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (r59Var2.getAlpha() != f3) {
            r59Var2.setAlpha(f3);
        }
        r59Var2.getLocationOnScreen(iArr6);
        l69Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = r59Var2.getScaleY() > 0.01f ? r59Var2.getScaleY() : 1.0f;
        float width = r59Var2.getWidth();
        if (l69Var.W == null) {
            LinearGradient j0 = l69.j0(false);
            l69Var.W = j0;
            paint4.setShader(j0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient j02 = l69.j0(true);
            l69Var.O = j02;
            paint3.setShader(j02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        v59 v59Var = this.c;
        v59Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((pl.M(12.0f) + v59Var.getHeight()) / scaleY) + f14;
        r04 r04Var = l69Var.y;
        if (r04Var != null) {
            float height2 = (f13 + v59Var.getHeight()) - l69Var.d0;
            paint2 = paint3;
            if (r04Var.L != height2) {
                r04Var.L = height2;
                r04Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        v59Var.getLocationOnScreen(l69Var.j0);
        r59Var2.getLocationOnScreen(l69Var.k0);
        float scaleX = (r0[0] - r4[0]) / r59Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((l69Var.b0 / scaleY) + scaleX, (l69Var.c0 / scaleY) + f14, ((v59Var.getWidth() - l69Var.b0) / scaleY) + scaleX, ((v59Var.getHeight() - l69Var.d0) / f15) + f14);
        paint6.setAlpha(rt7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        l69Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = pl.M(10.0f);
        float f16 = ((l69Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        l69Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, pl.M(200.0f) + r59Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        z69 z69Var3 = l69Var.d;
        float f19 = 90.0f;
        if (z69Var3 != null) {
            l69Var.e0 = l69Var.r - (z69Var3.H0() - pl.M(8.0f));
            float translationY = v59Var.getTranslationY();
            float f20 = l69Var.e0;
            if (translationY != f20) {
                v59Var.setTranslationY(f20);
                v59Var.invalidate();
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
                f8 = cq1.g(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (v59Var.getScaleX() != f8) {
                v59Var.setPivotX(v59Var.getWidth() / 2.0f);
                v59Var.setPivotY(v59Var.getHeight() / 2.0f);
                v59Var.setScaleX(f8);
                v59Var.setScaleY(f8);
                v59Var.invalidate();
            }
            if (v59Var.getAlpha() != f7) {
                v59Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (r59Var = l69Var.a0) != null) {
                r59Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = l69Var.L - f12;
        int i = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i >= r59Var2.getChildCount()) {
                break;
            }
            View childAt = r59Var2.getChildAt(i);
            if (childAt instanceof q59) {
                q59 q59Var = (q59) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float B = zt2.B(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (z69.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f24));
                        f6 = cq1.g(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (q59Var.r != f6) {
                    q59Var.r = f6;
                    q59Var.invalidate();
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
            float B2 = zt2.B(f22, max4, f23, 1.0f);
            if (l69Var.g0 == null) {
                l69Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            l69Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(l69Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, r59Var2.getHeight(), paint7);
            r59Var2.invalidate();
        }
        r04 r04Var2 = l69Var.y;
        if (r04Var2 != null) {
            RectF rectF4 = r04Var2.G;
            if (r04Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = r04Var2.E;
            l69Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            r59Var2.getLocationOnScreen(iArr7);
            float scaleX2 = r59Var2.getScaleX() > 0.01f ? r59Var2.getScaleX() : f5;
            float scaleY2 = r59Var2.getScaleY() > 0.01f ? r59Var2.getScaleY() : f5;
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
