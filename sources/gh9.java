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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gh9 implements Consumer {
    public final /* synthetic */ mh9 a;
    public final /* synthetic */ sg9 b;
    public final /* synthetic */ wg9 c;

    public /* synthetic */ gh9(mh9 mh9Var, sg9 sg9Var, wg9 wg9Var) {
        this.a = mh9Var;
        this.b = sg9Var;
        this.c = wg9Var;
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
        sg9 sg9Var;
        float z;
        Canvas canvas3 = (Canvas) obj;
        mh9 mh9Var = this.a;
        float[] fArr = mh9Var.W;
        int[] iArr2 = mh9Var.Y;
        int[] iArr3 = mh9Var.X;
        RectF rectF2 = mh9Var.V;
        RectF rectF3 = mh9Var.l0;
        Paint paint2 = mh9Var.S;
        Paint paint3 = mh9Var.N;
        int[] iArr4 = mh9Var.Q;
        Paint paint4 = mh9Var.k0;
        int[] iArr5 = mh9Var.P;
        Paint paint5 = mh9Var.U;
        Matrix matrix2 = mh9Var.T;
        sg9 sg9Var2 = this.b;
        if (sg9Var2.isVerticalScrollBarEnabled()) {
            sg9Var2.setVerticalScrollBarEnabled(false);
        }
        if (mh9Var.i0) {
            iArr = iArr2;
        } else {
            iArr = iArr2;
            kh9 kh9Var = mh9Var.h;
            if (kh9Var != null) {
                mh9Var.i0 = true;
                mh9.h0(kh9Var);
            }
        }
        if (mh9Var.h == null || Float.isNaN(mh9Var.O)) {
            return;
        }
        bi9 bi9Var = mh9Var.d;
        float l = bi9Var != null ? bi9Var.k1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - bi9Var.h6) / 150.0f)) - 1.0E-4f : !bi9Var.i6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - bi9Var.g6) / 470.0f) : 1.0f;
        bi9 bi9Var2 = mh9Var.d;
        boolean z2 = bi9Var2 != null && bi9Var2.k1 > 0.5f;
        float l2 = bi9Var2 != null ? Utilities.l(bi9Var2.j1) : 1.0f;
        float f11 = 1.0f - l2;
        boolean z3 = z2;
        float f12 = ds1.f(f11, f11, f11, 1.0f);
        float V0 = z3 ? mh9Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f13 = 1.0f - V0;
            max = ((1.0f - ((f13 * f13) * f13)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(sg9Var2.getScaleX(), (0.25f * f12) + 0.75f);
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
            mh9Var.d.invalidate();
        }
        if (max < f4) {
            sg9Var2.postInvalidateOnAnimation();
        }
        if (sg9Var2.getScaleX() != max) {
            paint = paint4;
            View view = sg9Var2;
            float f14 = 0.0f;
            while (true) {
                f5 = l;
                if (view == null || view == mh9Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f14 += view.getTop();
                view = (View) view.getParent();
                l = f5;
            }
            if (Float.isNaN(mh9Var.O)) {
                z = sg9Var2.getHeight();
                matrix = matrix2;
            } else {
                matrix = matrix2;
                z = xyb.z(mh9Var.O, f14, sg9Var2.getHeight(), 0.0f);
            }
            sg9Var2.setPivotX(sg9Var2.getWidth() / 2.0f);
            sg9Var2.setPivotY(z);
            sg9Var2.setScaleX(max);
            sg9Var2.setScaleY(max);
        } else {
            f5 = l;
            paint = paint4;
            matrix = matrix2;
        }
        if (sg9Var2.getAlpha() != f3) {
            sg9Var2.setAlpha(f3);
        }
        sg9Var2.getLocationOnScreen(iArr5);
        mh9Var.h.getLocationOnScreen(iArr4);
        float f15 = iArr5[1] - iArr4[1];
        float scaleY = sg9Var2.getScaleY() > 0.01f ? sg9Var2.getScaleY() : 1.0f;
        float width = sg9Var2.getWidth();
        if (mh9Var.Z == null) {
            LinearGradient q0 = mh9.q0(false);
            mh9Var.Z = q0;
            paint3.setShader(q0);
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint3.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient q02 = mh9.q0(true);
            mh9Var.R = q02;
            paint2.setShader(q02);
            paint2.setXfermode(new PorterDuffXfermode(mode));
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        wg9 wg9Var = this.c;
        wg9Var.getLocationOnScreen(iArr5);
        float f16 = iArr5[1] - iArr4[1];
        float f17 = (f16 - f15) / scaleY;
        float M = ((cn.M(12.0f) + wg9Var.getHeight()) / scaleY) + f17;
        q54 q54Var = mh9Var.y;
        if (q54Var != null) {
            float height = (f16 + wg9Var.getHeight()) - mh9Var.g0;
            if (q54Var.O != height) {
                q54Var.O = height;
                q54Var.invalidate();
            }
        }
        wg9Var.getLocationOnScreen(mh9Var.m0);
        sg9Var2.getLocationOnScreen(mh9Var.n0);
        float scaleX = (r0[0] - r9[0]) / sg9Var2.getScaleX();
        rectF3.set((mh9Var.e0 / scaleY) + scaleX, (mh9Var.f0 / scaleY) + f17, ((wg9Var.getWidth() - mh9Var.e0) / scaleY) + scaleX, ((wg9Var.getHeight() - mh9Var.g0) / scaleY) + f17);
        paint5.setAlpha(j38.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
        Matrix matrix3 = matrix;
        matrix3.setScale(1.0f, M - f17);
        matrix3.postTranslate(0.0f, f17);
        mh9Var.R.setLocalMatrix(matrix3);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f17, (-f15) / scaleY), width, M, paint2);
        float M2 = cn.M(10.0f);
        float f18 = ((mh9Var.O - f15) - M2) / scaleY;
        float f19 = M2 / scaleY;
        matrix3.setScale(1.0f, f19);
        matrix3.postTranslate(0.0f, f18);
        mh9Var.Z.setLocalMatrix(matrix3);
        canvas4.drawRect(0.0f, f18, width, Math.max(f19 + f18, cn.M(200.0f) + sg9Var2.getHeight()), paint3);
        boolean z4 = f5 < 1.0f && !z3;
        float f20 = z3 ? l2 : f5;
        bi9 bi9Var3 = mh9Var.d;
        float f21 = 90.0f;
        if (bi9Var3 != null) {
            mh9Var.h0 = mh9Var.r - (bi9Var3.H0() - cn.M(8.0f));
            float translationY = wg9Var.getTranslationY();
            float f22 = mh9Var.h0;
            if (translationY != f22) {
                wg9Var.setTranslationY(f22);
                wg9Var.invalidate();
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
                f10 = ds1.f(max3, 0.15f, max3, 1.0f);
                f9 = 1.0f - max3;
            }
            if (wg9Var.getScaleX() != f10) {
                wg9Var.setPivotX(wg9Var.getWidth() / 2.0f);
                wg9Var.setPivotY(wg9Var.getHeight() / 2.0f);
                wg9Var.setScaleX(f10);
                wg9Var.setScaleY(f10);
                wg9Var.invalidate();
            }
            if (wg9Var.getAlpha() != f9) {
                wg9Var.setAlpha(f9);
            }
            if ((f10 != 1.0f || f9 != 1.0f) && (sg9Var = mh9Var.d0) != null) {
                sg9Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f15);
        float f24 = mh9Var.O - f15;
        int i = 0;
        float f25 = 0.0f;
        while (true) {
            float f26 = f21;
            if (i >= sg9Var2.getChildCount()) {
                break;
            }
            View childAt = sg9Var2.getChildAt(i);
            if (childAt instanceof rg9) {
                rg9 rg9Var = (rg9) childAt;
                if (f25 == 0.0f) {
                    f25 = childAt.getHeight();
                }
                if (!z4 || f25 <= 0.0f) {
                    f7 = f5;
                    canvas2 = canvas4;
                    f8 = 1.0f;
                } else {
                    float C = ax2.C(f24, max4, f25, 1.0f);
                    float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (f5 >= 0.0f) {
                        float S = (bi9.S(Math.max(0.0f, Math.min(1.0f, ((f5 * 470.0f) - (Math.max(0.0f, ((f24 - height2) / f25) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        f7 = f5;
                        canvas2 = canvas4;
                        f8 = S;
                    } else {
                        f7 = f5;
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-f7) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f25) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f26));
                        f8 = ds1.f(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (rg9Var.r != f8) {
                    rg9Var.r = f8;
                    rg9Var.invalidate();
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
            float C2 = ax2.C(f24, max4, f25, 1.0f);
            if (mh9Var.j0 == null) {
                mh9Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            mh9Var.j0.setLocalMatrix(matrix3);
            Paint paint6 = paint;
            paint6.setShader(mh9Var.j0);
            if (paint6.getXfermode() == null) {
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, sg9Var2.getHeight(), paint6);
            sg9Var2.invalidate();
        }
        q54 q54Var2 = mh9Var.y;
        if (q54Var2 != null) {
            RectF rectF4 = q54Var2.J;
            if (q54Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = q54Var2.H;
            mh9Var.y.getLocationOnScreen(iArr3);
            int[] iArr6 = iArr;
            sg9Var2.getLocationOnScreen(iArr6);
            float scaleX2 = sg9Var2.getScaleX() > 0.01f ? sg9Var2.getScaleX() : f6;
            float scaleY2 = sg9Var2.getScaleY() > 0.01f ? sg9Var2.getScaleY() : f6;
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
