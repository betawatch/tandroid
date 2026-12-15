// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd4(t06 t06Var, RectF rectF) {
        this.a = (byte) 25;
        this.b = t06Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                vd4 vd4Var = (vd4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < vd4Var.getChildCount()) {
                    vd4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 1:
                vd4 vd4Var2 = (vd4) ((od4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vd4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < vd4Var2.getChildCount()) {
                    vd4Var2.getChildAt(i).setAlpha(min);
                    vd4Var2.getChildAt(i).setTranslationY((1.0f - vd4Var2.I) * bm.M(6.0f));
                    i++;
                }
                vd4Var2.requestLayout();
                break;
            case 2:
                qd4 qd4Var = (qd4) obj;
                qd4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd4Var.b();
                qd4Var.invalidate();
                break;
            case 3:
                hj4 hj4Var = (hj4) obj;
                hj4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hj4Var.invalidate();
                break;
            case 4:
                ((gk4) obj).f(valueAnimator);
                break;
            case 5:
                gk4 gk4Var = ((yj4) obj).F;
                gk4Var.G.invalidate();
                gk4Var.invalidate();
                break;
            case 6:
                el4 el4Var = (el4) obj;
                el4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = el4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = el4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 7:
                po4 po4Var = (po4) obj;
                po4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po4Var.i();
                break;
            case 8:
                qo4 qo4Var = (qo4) obj;
                qo4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo4Var.invalidate();
                break;
            case 9:
                ((up4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 10:
                ((jy4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                r05 r05Var = (r05) obj;
                r05Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r05Var.invalidate();
                break;
            case 12:
                g15 g15Var = (g15) obj;
                g15Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g15Var.invalidateSelf();
                break;
            case 13:
                t15 t15Var = (t15) obj;
                t15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t15Var.invalidate();
                ll4 ll4Var = t15Var.x;
                if (ll4Var != null) {
                    ll4Var.run();
                    break;
                }
                break;
            case 14:
                vf5 vf5Var = (vf5) obj;
                vf5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5Var.E1(true);
                vf5Var.k1.invalidate();
                vf5Var.F1.invalidate();
                break;
            case 15:
                if5 if5Var = (if5) obj;
                if5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if5Var.a.invalidate();
                break;
            case 16:
                lf5 lf5Var = (lf5) obj;
                lf5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf5 vf5Var2 = lf5Var.L;
                vf5Var2.F1.invalidate();
                vf5Var2.P3.invalidate();
                vf5Var2.b.invalidate();
                vf5Var2.A1();
                break;
            case 17:
                dh5 dh5Var = (dh5) obj;
                bh5 bh5Var = dh5Var.a;
                if (!dh5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    dh5Var.d0 = floatValue4;
                    dh5Var.W.setPinnedProgress(floatValue4);
                    bh5Var.setScaleX(1.0f - (dh5Var.d0 * 0.6f));
                    bh5Var.setScaleY(1.0f - (dh5Var.d0 * 0.6f));
                    if (dh5Var.Y) {
                        dh5Var.j();
                        break;
                    }
                }
                break;
            case 18:
                kh5 kh5Var = (kh5) obj;
                kh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kh5Var.d();
                break;
            case 19:
                kj5 kj5Var = (kj5) obj;
                mf0 mf0Var = kj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = kj5Var.I ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                mf0Var.setScaleX(f4);
                mf0Var.setScaleY(f4);
                if (!kj5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                kj5Var.J = floatValue5;
                kj5Var.invalidate();
                break;
            case 20:
                vm5 vm5Var = (vm5) obj;
                vm5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                vm5Var.invalidate();
                break;
            case 21:
                ku5 ku5Var = (ku5) obj;
                ku5Var.getClass();
                ku5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 22:
                xz5 xz5Var = (xz5) obj;
                xz5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xz5Var.b.invalidate();
                break;
            case 23:
                xz5 xz5Var2 = ((wz5) obj).e;
                xz5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                xz5Var2.b.invalidate();
                break;
            case 24:
                ((p06) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 25:
                t06 t06Var = (t06) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p06 p06Var = t06Var.E;
                if (p06Var != null) {
                    p06Var.setProgress(floatValue6);
                }
                t06Var.y(floatValue6);
                break;
            case 26:
                a36 a36Var = (a36) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a36Var.s = floatValue7;
                a36Var.d(floatValue7);
                break;
            case 27:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.p0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue8 < 0.5f ? (floatValue8 / 0.5f) * (-7.0f) : (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 28:
                mf6 mf6Var = (mf6) obj;
                mf6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf6Var.invalidateSelf();
                break;
            default:
                td8 td8Var = (td8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                td8Var.c.setAlpha(floatValue9);
                td8Var.a.setAlpha(bm.U1(0.0f, 0.5f, floatValue9));
                td8Var.invalidate();
                break;
        }
    }

    public /* synthetic */ nd4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
