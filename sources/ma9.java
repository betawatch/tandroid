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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma9 implements Consumer {
    public final /* synthetic */ sa9 a;
    public final /* synthetic */ z99 b;
    public final /* synthetic */ da9 c;

    public /* synthetic */ ma9(sa9 sa9Var, z99 z99Var, da9 da9Var) {
        this.a = sa9Var;
        this.b = z99Var;
        this.c = da9Var;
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
        z99 z99Var;
        Canvas canvas3 = (Canvas) obj;
        sa9 sa9Var = this.a;
        float[] fArr = sa9Var.T;
        int[] iArr3 = sa9Var.V;
        int[] iArr4 = sa9Var.U;
        RectF rectF2 = sa9Var.S;
        RectF rectF3 = sa9Var.i0;
        Paint paint3 = sa9Var.P;
        Paint paint4 = sa9Var.K;
        int[] iArr5 = sa9Var.N;
        Paint paint5 = sa9Var.h0;
        int[] iArr6 = sa9Var.M;
        Paint paint6 = sa9Var.R;
        Matrix matrix = sa9Var.Q;
        z99 z99Var2 = this.b;
        if (z99Var2.isVerticalScrollBarEnabled()) {
            z99Var2.setVerticalScrollBarEnabled(false);
        }
        if (sa9Var.f0) {
            iArr = iArr3;
        } else {
            iArr = iArr3;
            qa9 qa9Var = sa9Var.h;
            if (qa9Var != null) {
                sa9Var.f0 = true;
                sa9.a0(qa9Var);
            }
        }
        if (sa9Var.h == null || Float.isNaN(sa9Var.L)) {
            return;
        }
        hb9 hb9Var = sa9Var.d;
        float l = hb9Var != null ? hb9Var.h1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - hb9Var.e6) / 150.0f)) - 1.0E-4f : !hb9Var.f6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - hb9Var.d6) / 470.0f) : 1.0f;
        hb9 hb9Var2 = sa9Var.d;
        boolean z = hb9Var2 != null && hb9Var2.h1 > 0.5f;
        float l2 = hb9Var2 != null ? Utilities.l(hb9Var2.g1) : 1.0f;
        float f9 = 1.0f - l2;
        boolean z2 = z;
        float i = xr1.i(f9, f9, f9, 1.0f);
        float V0 = z2 ? sa9Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f10 = 1.0f - V0;
            max = ((1.0f - ((f10 * f10) * f10)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(z99Var2.getScaleX(), (0.25f * i) + 0.75f);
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
            sa9Var.d.invalidate();
        }
        if (max < f4) {
            z99Var2.postInvalidateOnAnimation();
        }
        if (z99Var2.getScaleX() != max) {
            View view = z99Var2;
            float f11 = 0.0f;
            while (true) {
                paint = paint5;
                if (view == null || view == sa9Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f11 += view.getTop();
                view = (View) view.getParent();
                paint5 = paint;
            }
            float height = Float.isNaN(sa9Var.L) ? z99Var2.getHeight() : Math.max(0.0f, Math.min(z99Var2.getHeight(), sa9Var.L - f11));
            z99Var2.setPivotX(z99Var2.getWidth() / 2.0f);
            z99Var2.setPivotY(height);
            z99Var2.setScaleX(max);
            z99Var2.setScaleY(max);
        } else {
            paint = paint5;
        }
        if (z99Var2.getAlpha() != f3) {
            z99Var2.setAlpha(f3);
        }
        z99Var2.getLocationOnScreen(iArr6);
        sa9Var.h.getLocationOnScreen(iArr5);
        float f12 = iArr6[1] - iArr5[1];
        float scaleY = z99Var2.getScaleY() > 0.01f ? z99Var2.getScaleY() : 1.0f;
        float width = z99Var2.getWidth();
        if (sa9Var.W == null) {
            LinearGradient j0 = sa9.j0(false);
            sa9Var.W = j0;
            paint4.setShader(j0);
            iArr2 = iArr5;
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint4.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient j02 = sa9.j0(true);
            sa9Var.O = j02;
            paint3.setShader(j02);
            paint3.setXfermode(new PorterDuffXfermode(mode));
            paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            iArr2 = iArr5;
        }
        da9 da9Var = this.c;
        da9Var.getLocationOnScreen(iArr6);
        float f13 = iArr6[1] - iArr2[1];
        float f14 = (f13 - f12) / scaleY;
        float M = ((bm.M(12.0f) + da9Var.getHeight()) / scaleY) + f14;
        n14 n14Var = sa9Var.y;
        if (n14Var != null) {
            float height2 = (f13 + da9Var.getHeight()) - sa9Var.d0;
            paint2 = paint3;
            if (n14Var.L != height2) {
                n14Var.L = height2;
                n14Var.invalidate();
            }
        } else {
            paint2 = paint3;
        }
        da9Var.getLocationOnScreen(sa9Var.j0);
        z99Var2.getLocationOnScreen(sa9Var.k0);
        float scaleX = (r0[0] - r4[0]) / z99Var2.getScaleX();
        float f15 = scaleY;
        rectF3.set((sa9Var.b0 / scaleY) + scaleX, (sa9Var.c0 / scaleY) + f14, ((da9Var.getWidth() - sa9Var.b0) / scaleY) + scaleX, ((da9Var.getHeight() - sa9Var.d0) / f15) + f14);
        paint6.setAlpha(xw7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint6);
        matrix.setScale(1.0f, M - f14);
        matrix.postTranslate(0.0f, f14);
        sa9Var.O.setLocalMatrix(matrix);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f14, (-f12) / f15), width, M, paint2);
        float M2 = bm.M(10.0f);
        float f16 = ((sa9Var.L - f12) - M2) / f15;
        float f17 = M2 / f15;
        matrix.setScale(1.0f, f17);
        matrix.postTranslate(0.0f, f16);
        sa9Var.W.setLocalMatrix(matrix);
        canvas4.drawRect(0.0f, f16, width, Math.max(f17 + f16, bm.M(200.0f) + z99Var2.getHeight()), paint4);
        boolean z3 = l < 1.0f && !z2;
        float f18 = z2 ? l2 : l;
        hb9 hb9Var3 = sa9Var.d;
        float f19 = 90.0f;
        if (hb9Var3 != null) {
            sa9Var.e0 = sa9Var.r - (hb9Var3.H0() - bm.M(8.0f));
            float translationY = da9Var.getTranslationY();
            float f20 = sa9Var.e0;
            if (translationY != f20) {
                da9Var.setTranslationY(f20);
                da9Var.invalidate();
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
                f8 = xr1.i(max3, 0.15f, max3, 1.0f);
                f7 = 1.0f - max3;
            }
            if (da9Var.getScaleX() != f8) {
                da9Var.setPivotX(da9Var.getWidth() / 2.0f);
                da9Var.setPivotY(da9Var.getHeight() / 2.0f);
                da9Var.setScaleX(f8);
                da9Var.setScaleY(f8);
                da9Var.invalidate();
            }
            if (da9Var.getAlpha() != f7) {
                da9Var.setAlpha(f7);
            }
            if ((f8 != 1.0f || f7 != 1.0f) && (z99Var = sa9Var.a0) != null) {
                z99Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f12);
        float f22 = sa9Var.L - f12;
        int i2 = 0;
        float f23 = 0.0f;
        while (true) {
            float f24 = f19;
            if (i2 >= z99Var2.getChildCount()) {
                break;
            }
            View childAt = z99Var2.getChildAt(i2);
            if (childAt instanceof y99) {
                y99 y99Var = (y99) childAt;
                if (f23 == 0.0f) {
                    f23 = childAt.getHeight();
                }
                if (!z3 || f23 <= 0.0f) {
                    canvas2 = canvas4;
                    f6 = 1.0f;
                } else {
                    float B = xu2.B(f22, max4, f23, 1.0f);
                    float height3 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (l >= 0.0f) {
                        canvas2 = canvas4;
                        f6 = (hb9.S(Math.max(0.0f, Math.min(1.0f, ((l * 470.0f) - (Math.max(0.0f, ((f22 - height3) / f23) - 0.5f) * Math.min(45.0f, 250.0f / B))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                    } else {
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-l) * 150.0f) - (Math.max(0.0f, ((height3 - max4) / f23) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, B - 1.0f)))) / f24));
                        f6 = xr1.i(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (y99Var.r != f6) {
                    y99Var.r = f6;
                    y99Var.invalidate();
                }
            } else {
                canvas2 = canvas4;
            }
            i2++;
            f19 = f24;
            canvas4 = canvas2;
        }
        Canvas canvas5 = canvas4;
        if (!z3 || f23 <= 0.0f) {
            canvas = canvas5;
            f5 = 1.0f;
        } else {
            float B2 = xu2.B(f22, max4, f23, 1.0f);
            if (sa9Var.g0 == null) {
                sa9Var.g0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            sa9Var.g0.setLocalMatrix(matrix);
            Paint paint7 = paint;
            paint7.setShader(sa9Var.g0);
            if (paint7.getXfermode() == null) {
                paint7.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, z99Var2.getHeight(), paint7);
            z99Var2.invalidate();
        }
        n14 n14Var2 = sa9Var.y;
        if (n14Var2 != null) {
            RectF rectF4 = n14Var2.G;
            if (n14Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = n14Var2.E;
            sa9Var.y.getLocationOnScreen(iArr4);
            int[] iArr7 = iArr;
            z99Var2.getLocationOnScreen(iArr7);
            float scaleX2 = z99Var2.getScaleX() > 0.01f ? z99Var2.getScaleX() : f5;
            float scaleY2 = z99Var2.getScaleY() > 0.01f ? z99Var2.getScaleY() : f5;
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
