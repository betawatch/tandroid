// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kg4(y56 y56Var, RectF rectF) {
        this.a = (byte) 26;
        this.b = y56Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                lg4 lg4Var = (lg4) obj;
                lg4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lg4Var.invalidate();
                break;
            case 1:
                ih4 ih4Var = (ih4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ih4Var.getChildCount()) {
                    ih4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 2:
                ih4 ih4Var2 = (ih4) ((bh4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ih4Var2.getChildCount()) {
                    ih4Var2.getChildAt(i).setAlpha(min);
                    ih4Var2.getChildAt(i).setTranslationY((1.0f - ih4Var2.L) * cm.M(6.0f));
                    i++;
                }
                ih4Var2.requestLayout();
                break;
            case 3:
                dh4 dh4Var = (dh4) obj;
                dh4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dh4Var.b();
                dh4Var.invalidate();
                break;
            case 4:
                vm4 vm4Var = (vm4) obj;
                vm4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm4Var.invalidate();
                break;
            case 5:
                ((wn4) obj).f(valueAnimator);
                break;
            case 6:
                wn4 wn4Var = ((on4) obj).F;
                wn4Var.J.invalidate();
                wn4Var.invalidate();
                break;
            case 7:
                vo4 vo4Var = (vo4) obj;
                vo4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = vo4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = vo4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 8:
                hs4 hs4Var = (hs4) obj;
                hs4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hs4Var.i();
                break;
            case 9:
                is4 is4Var = (is4) obj;
                is4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                is4Var.invalidate();
                break;
            case 10:
                ((nt4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                ((m25) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                u45 u45Var = (u45) obj;
                u45Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u45Var.invalidate();
                break;
            case 13:
                j55 j55Var = (j55) obj;
                j55Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j55Var.invalidateSelf();
                break;
            case 14:
                w55 w55Var = (w55) obj;
                w55Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w55Var.invalidate();
                cp4 cp4Var = w55Var.x;
                if (cp4Var != null) {
                    cp4Var.run();
                    break;
                }
                break;
            case 15:
                rk5 rk5Var = (rk5) obj;
                rk5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rk5Var.E1(true);
                rk5Var.n1.invalidate();
                rk5Var.I1.invalidate();
                break;
            case 16:
                ek5 ek5Var = (ek5) obj;
                ek5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek5Var.a.invalidate();
                break;
            case 17:
                hk5 hk5Var = (hk5) obj;
                hk5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rk5 rk5Var2 = hk5Var.L;
                rk5Var2.I1.invalidate();
                rk5Var2.S3.invalidate();
                rk5Var2.b.invalidate();
                rk5Var2.A1();
                break;
            case 18:
                yl5 yl5Var = (yl5) obj;
                wl5 wl5Var = yl5Var.a;
                if (!yl5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    yl5Var.g0 = floatValue4;
                    yl5Var.Z.setPinnedProgress(floatValue4);
                    wl5Var.setScaleX(1.0f - (yl5Var.g0 * 0.6f));
                    wl5Var.setScaleY(1.0f - (yl5Var.g0 * 0.6f));
                    if (yl5Var.b0) {
                        yl5Var.j();
                        break;
                    }
                }
                break;
            case 19:
                fm5 fm5Var = (fm5) obj;
                fm5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fm5Var.d();
                break;
            case 20:
                fo5 fo5Var = (fo5) obj;
                xf0 xf0Var = fo5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = fo5Var.L ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                xf0Var.setScaleX(f4);
                xf0Var.setScaleY(f4);
                if (!fo5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                fo5Var.M = floatValue5;
                fo5Var.invalidate();
                break;
            case 21:
                pr5 pr5Var = (pr5) obj;
                pr5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                pr5Var.invalidate();
                break;
            case 22:
                gz5 gz5Var = (gz5) obj;
                gz5Var.getClass();
                gz5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 23:
                c56 c56Var = (c56) obj;
                c56Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c56Var.b.invalidate();
                break;
            case 24:
                c56 c56Var2 = ((b56) obj).e;
                c56Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                c56Var2.b.invalidate();
                break;
            case 25:
                ((u56) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                y56 y56Var = (y56) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u56 u56Var = y56Var.E;
                if (u56Var != null) {
                    u56Var.setProgress(floatValue6);
                }
                y56Var.y(floatValue6);
                break;
            case 27:
                h86 h86Var = (h86) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h86Var.s = floatValue7;
                h86Var.d(floatValue7);
                break;
            case 28:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.s0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.f0 = floatValue8 < 0.5f ? (floatValue8 / 0.5f) * (-7.0f) : (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            default:
                sk6 sk6Var = (sk6) obj;
                sk6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sk6Var.invalidateSelf();
                break;
        }
    }

    public /* synthetic */ kg4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
