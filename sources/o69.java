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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class o69 implements Consumer {
    public final /* synthetic */ u69 a;
    public final /* synthetic */ a69 b;
    public final /* synthetic */ e69 c;

    public /* synthetic */ o69(u69 u69Var, a69 a69Var, e69 e69Var) {
        this.a = u69Var;
        this.b = a69Var;
        this.c = e69Var;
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
        a69 a69Var;
        Canvas canvas3 = (Canvas) obj;
        u69 u69Var = this.a;
        float[] fArr = u69Var.T;
        int[] iArr3 = u69Var.V;
        int[] iArr4 = u69Var.U;
        RectF rectF2 = u69Var.S;
        RectF rectF3 = u69Var.i0;
        Paint paint3 = u69Var.P;
        Paint paint4 = u69Var.K;
        int[] iArr5 = u69Var.N;
        Paint paint5 = u69Var.h0;
        int[] iArr6 = u69Var.M;
        Paint paint6 = u69Var.R;
        Matrix matrix = u69Var.Q;
        a69 a69Var2 = this.b;
        if (a69Var2.isVerticalScrollBarEnabled()) {
            a69Var2.setVerticalScrollBarEnabled(false);
        }
        if (u69Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            s69 s69Var = u69Var.h;
            if (s69Var != null) {
                u69Var.f0 = true;
                u69.a0(s69Var);
            }
        }
        if (u69Var.h == null || Float.isNaN(u69Var.L)) {
            return;
        }
        i79 i79Var = u69Var.d;
        float l = i79Var != null ? i79Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - i79Var.e6) / 150.0f)) - 1.0E-4f : !i79Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - i79Var.d6) / 470.0f) : 1.0f;
        i79 i79Var2 = u69Var.d;
        boolean z = i79Var2 != null && i79Var2.h1 > 0.5f;
        float l2 = i79Var2 != null ? Utilities.l(i79Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float h = iq1.h(f9, f9, f9, 1.0f);
        float V0 = z2 ? u69Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(a69Var2.getScaleX(), (0.25f * h) + 0.75f);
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
            u69Var.d.invalidate();
        }
        if (max < f4) {
            a69Var2.postInvalidateOnAnimation();
        }
        if (a69Var2.getScaleX() != max) {
            View view = a69Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == u69Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(u69Var.L) ? a69Var2.getHeight() : Math.max(0.0f, Math.min(a69Var2.getHeight(), u69Var.L - f11));
            a69Var2.setPivotX(a69Var2.getWidth() / 2.0f);
            a69Var2.setPivotY(height);
            a69Var2.setScaleX(max);
            a69Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (a69Var2.getAlpha() != f3) {
            a69Var2.setAlpha(f3);
        }
        a69Var2.getLocationOnScreen(iArr6);
        u69Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = a69Var2.getScaleY() > 0.01f ? a69Var2.getScaleY() : 1.0f;
        float width = a69Var2.getWidth();
        if (u69Var.W == null) {
            LinearGradient j0 = u69.j0(false);
            u69Var.W = j0;
            paint4.setShader(j0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient j02 = u69.j0(true);
            u69Var.O = j02;
            paint3.setShader(j02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        e69 e69Var = this.c;
        e69Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((ul.M(12.0f) + e69Var.getHeight()) / scaleY) + f14;
        v04 v04Var = u69Var.y;
        if (v04Var != null) {
            float height2 = (f13 + e69Var.getHeight()) - u69Var.d0;
            paint2 = paint3;
            if (v04Var.L != height2) {
                v04Var.L = height2;
                v04Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        e69Var.getLocationOnScreen(u69Var.j0);
        a69Var2.getLocationOnScreen(u69Var.k0);
        float scaleX = (r0[0] - r4[0]) / a69Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((u69Var.b0 / scaleY) + scaleX, (u69Var.c0 / scaleY) + f14, ((e69Var.getWidth() - u69Var.b0) / scaleY) + scaleX, ((e69Var.getHeight() - u69Var.d0) / f15) + f14);
        paint6.setAlpha(yt7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        u69Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = ul.M(10.0f);
        float f16 = ((u69Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        u69Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, ul.M(200.0f) + a69Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        i79 i79Var3 = u69Var.d;
        float f19 = 90.0f;
        if (i79Var3 != null) {
            u69Var.e0 = u69Var.r - (i79Var3.H0() - ul.M(8.0f));
            float translationY = e69Var.getTranslationY();
            float f20 = u69Var.e0;
            if (translationY != f20) {
                e69Var.setTranslationY(f20);
                e69Var.invalidate();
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
                f8 = iq1.h(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (e69Var.getScaleX() != f8) {
                e69Var.setPivotX(e69Var.getWidth() / 2.0f);
                e69Var.setPivotY(e69Var.getHeight() / 2.0f);
                e69Var.setScaleX(f8);
                e69Var.setScaleY(f8);
                e69Var.invalidate();
            }
            if (e69Var.getAlpha() != f7) {
                e69Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (a69Var = u69Var.a0) != null) {
                a69Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = u69Var.L - f12;
        int i = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i >= a69Var2.getChildCount()) {
                break;
            }
            View childAt = a69Var2.getChildAt(i);
            if (childAt instanceof z59) {
                z59 z59Var = (z59) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float B = gu2.B(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (i79.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f24));
                        f6 = iq1.h(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (z59Var.r != f6) {
                    z59Var.r = f6;
                    z59Var.invalidate();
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
            float B2 = gu2.B(f22, max4, f23, 1.0f);
            if (u69Var.g0 == null) {
                u69Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            u69Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(u69Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, a69Var2.getHeight(), paint7);
            a69Var2.invalidate();
        }
        v04 v04Var2 = u69Var.y;
        if (v04Var2 != null) {
            RectF rectF4 = v04Var2.G;
            if (v04Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = v04Var2.E;
            u69Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            a69Var2.getLocationOnScreen(iArr7);
            float scaleX2 = a69Var2.getScaleX() > 0.01f ? a69Var2.getScaleX() : f5;
            float scaleY2 = a69Var2.getScaleY() > 0.01f ? a69Var2.getScaleY() : f5;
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
