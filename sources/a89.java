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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a89 implements Consumer {
    public final /* synthetic */ i89 a;
    public final /* synthetic */ n79 b;
    public final /* synthetic */ r79 c;

    public /* synthetic */ a89(i89 i89Var, n79 n79Var, r79 r79Var) {
        this.a = i89Var;
        this.b = n79Var;
        this.c = r79Var;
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
        n79 n79Var;
        float z;
        Canvas canvas3 = (Canvas) obj;
        i89 i89Var = this.a;
        float[] fArr = i89Var.W;
        int[] iArr2 = i89Var.Y;
        int[] iArr3 = i89Var.X;
        RectF rectF2 = i89Var.V;
        RectF rectF3 = i89Var.l0;
        Paint paint2 = i89Var.S;
        Paint paint3 = i89Var.N;
        int[] iArr4 = i89Var.Q;
        Paint paint4 = i89Var.k0;
        int[] iArr5 = i89Var.P;
        Paint paint5 = i89Var.U;
        Matrix matrix2 = i89Var.T;
        n79 n79Var2 = this.b;
        if (n79Var2.isVerticalScrollBarEnabled()) {
            n79Var2.setVerticalScrollBarEnabled(false);
        }
        if (i89Var.i0) {
            iArr = iArr2;
        } else {
            iArr = iArr2;
            g89 g89Var = i89Var.h;
            if (g89Var != null) {
                i89Var.i0 = true;
                i89.i0(g89Var);
            }
        }
        if (i89Var.h == null || Float.isNaN(i89Var.O)) {
            return;
        }
        w89 w89Var = i89Var.d;
        float l = w89Var != null ? w89Var.k1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - w89Var.h6) / 150.0f)) - 1.0E-4f : !w89Var.i6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - w89Var.g6) / 470.0f) : 1.0f;
        w89 w89Var2 = i89Var.d;
        boolean z2 = w89Var2 != null && w89Var2.k1 > 0.5f;
        float l2 = w89Var2 != null ? Utilities.l(w89Var2.j1) : 1.0f;
        float f11 = 1.0f - l2;
        boolean z3 = z2;
        float f12 = mq1.f(f11, f11, f11, 1.0f);
        float V0 = z3 ? i89Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f13 = 1.0f - V0;
            max = ((1.0f - ((f13 * f13) * f13)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(n79Var2.getScaleX(), (0.25f * f12) + 0.75f);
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
            i89Var.d.invalidate();
        }
        if (max < f4) {
            n79Var2.postInvalidateOnAnimation();
        }
        if (n79Var2.getScaleX() != max) {
            paint = paint4;
            View view = n79Var2;
            float f14 = 0.0f;
            while (true) {
                f5 = l;
                if (view == null || view == i89Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f14 += view.getTop();
                view = (View) view.getParent();
                l = f5;
            }
            if (Float.isNaN(i89Var.O)) {
                z = n79Var2.getHeight();
                matrix = matrix2;
            } else {
                matrix = matrix2;
                z = emb.z(i89Var.O, f14, n79Var2.getHeight(), 0.0f);
            }
            n79Var2.setPivotX(n79Var2.getWidth() / 2.0f);
            n79Var2.setPivotY(z);
            n79Var2.setScaleX(max);
            n79Var2.setScaleY(max);
        } else {
            f5 = l;
            paint = paint4;
            matrix = matrix2;
        }
        if (n79Var2.getAlpha() != f3) {
            n79Var2.setAlpha(f3);
        }
        n79Var2.getLocationOnScreen(iArr5);
        i89Var.h.getLocationOnScreen(iArr4);
        float f15 = iArr5[1] - iArr4[1];
        float scaleY = n79Var2.getScaleY() > 0.01f ? n79Var2.getScaleY() : 1.0f;
        float width = n79Var2.getWidth();
        if (i89Var.Z == null) {
            LinearGradient r0 = i89.r0(false);
            i89Var.Z = r0;
            paint3.setShader(r0);
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint3.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient r02 = i89.r0(true);
            i89Var.R = r02;
            paint2.setShader(r02);
            paint2.setXfermode(new PorterDuffXfermode(mode));
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        r79 r79Var = this.c;
        r79Var.getLocationOnScreen(iArr5);
        float f16 = iArr5[1] - iArr4[1];
        float f17 = (f16 - f15) / scaleY;
        float M = ((nm.M(12.0f) + r79Var.getHeight()) / scaleY) + f17;
        g24 g24Var = i89Var.y;
        if (g24Var != null) {
            float height = (f16 + r79Var.getHeight()) - i89Var.g0;
            if (g24Var.O != height) {
                g24Var.O = height;
                g24Var.invalidate();
            }
        }
        r79Var.getLocationOnScreen(i89Var.m0);
        n79Var2.getLocationOnScreen(i89Var.n0);
        float scaleX = (r0[0] - r9[0]) / n79Var2.getScaleX();
        rectF3.set((i89Var.e0 / scaleY) + scaleX, (i89Var.f0 / scaleY) + f17, ((r79Var.getWidth() - i89Var.e0) / scaleY) + scaleX, ((r79Var.getHeight() - i89Var.g0) / scaleY) + f17);
        paint5.setAlpha(yv7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
        Matrix matrix3 = matrix;
        matrix3.setScale(1.0f, M - f17);
        matrix3.postTranslate(0.0f, f17);
        i89Var.R.setLocalMatrix(matrix3);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f17, (-f15) / scaleY), width, M, paint2);
        float M2 = nm.M(10.0f);
        float f18 = ((i89Var.O - f15) - M2) / scaleY;
        float f19 = M2 / scaleY;
        matrix3.setScale(1.0f, f19);
        matrix3.postTranslate(0.0f, f18);
        i89Var.Z.setLocalMatrix(matrix3);
        canvas4.drawRect(0.0f, f18, width, Math.max(f19 + f18, nm.M(200.0f) + n79Var2.getHeight()), paint3);
        boolean z4 = f5 < 1.0f && !z3;
        float f20 = z3 ? l2 : f5;
        w89 w89Var3 = i89Var.d;
        float f21 = 90.0f;
        if (w89Var3 != null) {
            i89Var.h0 = i89Var.r - (w89Var3.H0() - nm.M(8.0f));
            float translationY = r79Var.getTranslationY();
            float f22 = i89Var.h0;
            if (translationY != f22) {
                r79Var.setTranslationY(f22);
                r79Var.invalidate();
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
                f10 = mq1.f(max3, 0.15f, max3, 1.0f);
                f9 = 1.0f - max3;
            }
            if (r79Var.getScaleX() != f10) {
                r79Var.setPivotX(r79Var.getWidth() / 2.0f);
                r79Var.setPivotY(r79Var.getHeight() / 2.0f);
                r79Var.setScaleX(f10);
                r79Var.setScaleY(f10);
                r79Var.invalidate();
            }
            if (r79Var.getAlpha() != f9) {
                r79Var.setAlpha(f9);
            }
            if ((f10 != 1.0f || f9 != 1.0f) && (n79Var = i89Var.d0) != null) {
                n79Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f15);
        float f24 = i89Var.O - f15;
        int i = 0;
        float f25 = 0.0f;
        while (true) {
            float f26 = f21;
            if (i >= n79Var2.getChildCount()) {
                break;
            }
            View childAt = n79Var2.getChildAt(i);
            if (childAt instanceof m79) {
                m79 m79Var = (m79) childAt;
                if (f25 == 0.0f) {
                    f25 = childAt.getHeight();
                }
                if (!z4 || f25 <= 0.0f) {
                    f7 = f5;
                    canvas2 = canvas4;
                    f8 = 1.0f;
                } else {
                    float C = du2.C(f24, max4, f25, 1.0f);
                    float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (f5 >= 0.0f) {
                        float S = (w89.S(Math.max(0.0f, Math.min(1.0f, ((f5 * 470.0f) - (Math.max(0.0f, ((f24 - height2) / f25) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        f7 = f5;
                        canvas2 = canvas4;
                        f8 = S;
                    } else {
                        f7 = f5;
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-f7) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f25) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f26));
                        f8 = mq1.f(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (m79Var.r != f8) {
                    m79Var.r = f8;
                    m79Var.invalidate();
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
            float C2 = du2.C(f24, max4, f25, 1.0f);
            if (i89Var.j0 == null) {
                i89Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            i89Var.j0.setLocalMatrix(matrix3);
            Paint paint6 = paint;
            paint6.setShader(i89Var.j0);
            if (paint6.getXfermode() == null) {
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, n79Var2.getHeight(), paint6);
            n79Var2.invalidate();
        }
        g24 g24Var2 = i89Var.y;
        if (g24Var2 != null) {
            RectF rectF4 = g24Var2.J;
            if (g24Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = g24Var2.H;
            i89Var.y.getLocationOnScreen(iArr3);
            int[] iArr6 = iArr;
            n79Var2.getLocationOnScreen(iArr6);
            float scaleX2 = n79Var2.getScaleX() > 0.01f ? n79Var2.getScaleX() : f6;
            float scaleY2 = n79Var2.getScaleY() > 0.01f ? n79Var2.getScaleY() : f6;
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
