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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class c19 implements Consumer {
    public final /* synthetic */ h19 a;
    public final /* synthetic */ o09 b;
    public final /* synthetic */ s09 c;

    public /* synthetic */ c19(h19 h19Var, o09 o09Var, s09 s09Var) {
        this.a = h19Var;
        this.b = o09Var;
        this.c = s09Var;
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
        o09 o09Var;
        float y;
        Canvas canvas3 = (Canvas) obj;
        h19 h19Var = this.a;
        float[] fArr = h19Var.W;
        int[] iArr2 = h19Var.Y;
        int[] iArr3 = h19Var.X;
        RectF rectF2 = h19Var.V;
        RectF rectF3 = h19Var.l0;
        Paint paint2 = h19Var.S;
        Paint paint3 = h19Var.N;
        int[] iArr4 = h19Var.Q;
        Paint paint4 = h19Var.k0;
        int[] iArr5 = h19Var.P;
        Paint paint5 = h19Var.U;
        Matrix matrix2 = h19Var.T;
        o09 o09Var2 = this.b;
        if (o09Var2.isVerticalScrollBarEnabled()) {
            o09Var2.setVerticalScrollBarEnabled(false);
        }
        if (h19Var.i0) {
            iArr = iArr2;
        } else {
            iArr = iArr2;
            f19 f19Var = h19Var.h;
            if (f19Var != null) {
                h19Var.i0 = true;
                h19.g0(f19Var);
            }
        }
        if (h19Var.h == null || Float.isNaN(h19Var.O)) {
            return;
        }
        v19 v19Var = h19Var.d;
        float l = v19Var != null ? v19Var.k1 < 0.5f ? (-Utilities.l((AnimationUtils.currentAnimationTimeMillis() - v19Var.m6) / 150.0f)) - 1.0E-4f : !v19Var.n6 ? 0.0f : Utilities.l((AnimationUtils.currentAnimationTimeMillis() - v19Var.l6) / 470.0f) : 1.0f;
        v19 v19Var2 = h19Var.d;
        boolean z = v19Var2 != null && v19Var2.k1 > 0.5f;
        float l2 = v19Var2 != null ? Utilities.l(v19Var2.j1) : 1.0f;
        float f11 = 1.0f - l2;
        boolean z2 = z;
        float f12 = op1.f(f11, f11, f11, 1.0f);
        float V0 = z2 ? h19Var.d.V0() : -1.0f;
        if (V0 >= 0.0f) {
            float f13 = 1.0f - V0;
            max = ((1.0f - ((f13 * f13) * f13)) * 0.25f) + 0.75f;
            f = V0;
        } else if (l2 >= 0.999f) {
            f = V0;
            max = 1.0f;
        } else {
            f = V0;
            max = Math.max(o09Var2.getScaleX(), (0.25f * f12) + 0.75f);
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
            h19Var.d.invalidate();
        }
        if (max < f4) {
            o09Var2.postInvalidateOnAnimation();
        }
        if (o09Var2.getScaleX() != max) {
            paint = paint4;
            View view = o09Var2;
            float f14 = 0.0f;
            while (true) {
                f5 = l;
                if (view == null || view == h19Var.h || !(view.getParent() instanceof View)) {
                    break;
                }
                f14 += view.getTop();
                view = (View) view.getParent();
                l = f5;
            }
            if (Float.isNaN(h19Var.O)) {
                y = o09Var2.getHeight();
                matrix = matrix2;
            } else {
                matrix = matrix2;
                y = dja.y(h19Var.O, f14, o09Var2.getHeight(), 0.0f);
            }
            o09Var2.setPivotX(o09Var2.getWidth() / 2.0f);
            o09Var2.setPivotY(y);
            o09Var2.setScaleX(max);
            o09Var2.setScaleY(max);
        } else {
            f5 = l;
            paint = paint4;
            matrix = matrix2;
        }
        if (o09Var2.getAlpha() != f3) {
            o09Var2.setAlpha(f3);
        }
        o09Var2.getLocationOnScreen(iArr5);
        h19Var.h.getLocationOnScreen(iArr4);
        float f15 = iArr5[1] - iArr4[1];
        float scaleY = o09Var2.getScaleY() > 0.01f ? o09Var2.getScaleY() : 1.0f;
        float width = o09Var2.getWidth();
        if (h19Var.Z == null) {
            LinearGradient r0 = h19.r0(false);
            h19Var.Z = r0;
            paint3.setShader(r0);
            PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
            paint3.setXfermode(new PorterDuffXfermode(mode));
            LinearGradient r02 = h19.r0(true);
            h19Var.R = r02;
            paint2.setShader(r02);
            paint2.setXfermode(new PorterDuffXfermode(mode));
            paint5.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        }
        s09 s09Var = this.c;
        s09Var.getLocationOnScreen(iArr5);
        float f16 = iArr5[1] - iArr4[1];
        float f17 = (f16 - f15) / scaleY;
        float M = ((pm.M(12.0f) + s09Var.getHeight()) / scaleY) + f17;
        yy3 yy3Var = h19Var.y;
        if (yy3Var != null) {
            float height = (f16 + s09Var.getHeight()) - h19Var.g0;
            if (yy3Var.O != height) {
                yy3Var.O = height;
                yy3Var.invalidate();
            }
        }
        s09Var.getLocationOnScreen(h19Var.m0);
        o09Var2.getLocationOnScreen(h19Var.n0);
        float scaleX = (r0[0] - r9[0]) / o09Var2.getScaleX();
        rectF3.set((h19Var.e0 / scaleY) + scaleX, (h19Var.f0 / scaleY) + f17, ((s09Var.getWidth() - h19Var.e0) / scaleY) + scaleX, ((s09Var.getHeight() - h19Var.g0) / scaleY) + f17);
        paint5.setAlpha(jq7.d4);
        canvas3.drawRoundRect(rectF3, rectF3.height() / 2.0f, rectF3.height() / 2.0f, paint5);
        Matrix matrix3 = matrix;
        matrix3.setScale(1.0f, M - f17);
        matrix3.postTranslate(0.0f, f17);
        h19Var.R.setLocalMatrix(matrix3);
        Canvas canvas4 = canvas3;
        canvas4.drawRect(0.0f, Math.min(f17, (-f15) / scaleY), width, M, paint2);
        float M2 = pm.M(10.0f);
        float f18 = ((h19Var.O - f15) - M2) / scaleY;
        float f19 = M2 / scaleY;
        matrix3.setScale(1.0f, f19);
        matrix3.postTranslate(0.0f, f18);
        h19Var.Z.setLocalMatrix(matrix3);
        canvas4.drawRect(0.0f, f18, width, Math.max(f19 + f18, pm.M(200.0f) + o09Var2.getHeight()), paint3);
        boolean z3 = f5 < 1.0f && !z2;
        float f20 = z2 ? l2 : f5;
        v19 v19Var3 = h19Var.d;
        float f21 = 90.0f;
        if (v19Var3 != null) {
            h19Var.h0 = h19Var.r - (v19Var3.H0() - pm.M(8.0f));
            float translationY = s09Var.getTranslationY();
            float f22 = h19Var.h0;
            if (translationY != f22) {
                s09Var.setTranslationY(f22);
                s09Var.invalidate();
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
                f10 = op1.f(max3, 0.15f, max3, 1.0f);
                f9 = 1.0f - max3;
            }
            if (s09Var.getScaleX() != f10) {
                s09Var.setPivotX(s09Var.getWidth() / 2.0f);
                s09Var.setPivotY(s09Var.getHeight() / 2.0f);
                s09Var.setScaleX(f10);
                s09Var.setScaleY(f10);
                s09Var.invalidate();
            }
            if (s09Var.getAlpha() != f9) {
                s09Var.setAlpha(f9);
            }
            if ((f10 != 1.0f || f9 != 1.0f) && (o09Var = h19Var.d0) != null) {
                o09Var.postInvalidateOnAnimation();
            }
        }
        float max4 = Math.max(0.0f, -f15);
        float f24 = h19Var.O - f15;
        int i = 0;
        float f25 = 0.0f;
        while (true) {
            float f26 = f21;
            if (i >= o09Var2.getChildCount()) {
                break;
            }
            View childAt = o09Var2.getChildAt(i);
            if (childAt instanceof n09) {
                n09 n09Var = (n09) childAt;
                if (f25 == 0.0f) {
                    f25 = childAt.getHeight();
                }
                if (!z3 || f25 <= 0.0f) {
                    f7 = f5;
                    canvas2 = canvas4;
                    f8 = 1.0f;
                } else {
                    float C = sr2.C(f24, max4, f25, 1.0f);
                    float height2 = (childAt.getHeight() / 2.0f) + childAt.getTop();
                    if (f5 >= 0.0f) {
                        float S = (v19.S(Math.max(0.0f, Math.min(1.0f, ((f5 * 470.0f) - (Math.max(0.0f, ((f24 - height2) / f25) - 0.5f) * Math.min(45.0f, 250.0f / C))) / 220.0f)), 1.2f) * 0.5f) + 0.5f;
                        f7 = f5;
                        canvas2 = canvas4;
                        f8 = S;
                    } else {
                        f7 = f5;
                        canvas2 = canvas4;
                        float max5 = Math.max(0.0f, Math.min(1.0f, (((-f7) * 150.0f) - (Math.max(0.0f, ((height2 - max4) / f25) - 0.5f) * Math.min(25.0f, 60.0f / Math.max(1.0f, C - 1.0f)))) / f26));
                        f8 = op1.f(max5, 0.4f, max5, 1.0f);
                    }
                }
                if (n09Var.r != f8) {
                    n09Var.r = f8;
                    n09Var.invalidate();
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
        if (!z3 || f25 <= 0.0f) {
            canvas = canvas5;
            f6 = 1.0f;
        } else {
            float C2 = sr2.C(f24, max4, f25, 1.0f);
            if (h19Var.j0 == null) {
                h19Var.j0 = new LinearGradient(0.0f, 0.0f, 0.0f, 1.0f, 0, -16777216, Shader.TileMode.CLAMP);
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
            h19Var.j0.setLocalMatrix(matrix3);
            Paint paint6 = paint;
            paint6.setShader(h19Var.j0);
            if (paint6.getXfermode() == null) {
                paint6.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            }
            canvas = canvas5;
            canvas.drawRect(0.0f, 0.0f, width, o09Var2.getHeight(), paint6);
            o09Var2.invalidate();
        }
        yy3 yy3Var2 = h19Var.y;
        if (yy3Var2 != null) {
            RectF rectF4 = yy3Var2.J;
            if (yy3Var2.y <= 0.003f || rectF4.isEmpty()) {
                return;
            }
            RectF rectF5 = rectF;
            rectF5.set(rectF4);
            fArr[0] = rectF4.height() / 2.0f;
            fArr[1] = yy3Var2.H;
            h19Var.y.getLocationOnScreen(iArr3);
            int[] iArr6 = iArr;
            o09Var2.getLocationOnScreen(iArr6);
            float scaleX2 = o09Var2.getScaleX() > 0.01f ? o09Var2.getScaleX() : f6;
            float scaleY2 = o09Var2.getScaleY() > 0.01f ? o09Var2.getScaleY() : f6;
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
