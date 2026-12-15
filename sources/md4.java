// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class md4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ md4(s06 s06Var, RectF rectF) {
        this.a = (byte) 25;
        this.b = s06Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ud4 ud4Var = (ud4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ud4Var.getChildCount()) {
                    ud4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 1:
                ud4 ud4Var2 = (ud4) ((nd4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ud4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ud4Var2.getChildCount()) {
                    ud4Var2.getChildAt(i).setAlpha(min);
                    ud4Var2.getChildAt(i).setTranslationY((1.0f - ud4Var2.I) * bm.M(6.0f));
                    i++;
                }
                ud4Var2.requestLayout();
                break;
            case 2:
                pd4 pd4Var = (pd4) obj;
                pd4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd4Var.b();
                pd4Var.invalidate();
                break;
            case 3:
                gj4 gj4Var = (gj4) obj;
                gj4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gj4Var.invalidate();
                break;
            case 4:
                ((fk4) obj).f(valueAnimator);
                break;
            case 5:
                fk4 fk4Var = ((xj4) obj).F;
                fk4Var.G.invalidate();
                fk4Var.invalidate();
                break;
            case 6:
                dl4 dl4Var = (dl4) obj;
                dl4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = dl4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = dl4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 7:
                oo4 oo4Var = (oo4) obj;
                oo4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                oo4Var.i();
                break;
            case 8:
                po4 po4Var = (po4) obj;
                po4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                po4Var.invalidate();
                break;
            case 9:
                ((tp4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 10:
                ((iy4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 11:
                q05 q05Var = (q05) obj;
                q05Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q05Var.invalidate();
                break;
            case 12:
                f15 f15Var = (f15) obj;
                f15Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f15Var.invalidateSelf();
                break;
            case 13:
                s15 s15Var = (s15) obj;
                s15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s15Var.invalidate();
                kl4 kl4Var = s15Var.x;
                if (kl4Var != null) {
                    kl4Var.run();
                    break;
                }
                break;
            case 14:
                uf5 uf5Var = (uf5) obj;
                uf5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf5Var.E1(true);
                uf5Var.k1.invalidate();
                uf5Var.F1.invalidate();
                break;
            case 15:
                hf5 hf5Var = (hf5) obj;
                hf5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hf5Var.a.invalidate();
                break;
            case 16:
                kf5 kf5Var = (kf5) obj;
                kf5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf5 uf5Var2 = kf5Var.L;
                uf5Var2.F1.invalidate();
                uf5Var2.P3.invalidate();
                uf5Var2.b.invalidate();
                uf5Var2.A1();
                break;
            case 17:
                ch5 ch5Var = (ch5) obj;
                ah5 ah5Var = ch5Var.a;
                if (!ch5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ch5Var.d0 = floatValue4;
                    ch5Var.W.setPinnedProgress(floatValue4);
                    ah5Var.setScaleX(1.0f - (ch5Var.d0 * 0.6f));
                    ah5Var.setScaleY(1.0f - (ch5Var.d0 * 0.6f));
                    if (ch5Var.Y) {
                        ch5Var.j();
                        break;
                    }
                }
                break;
            case 18:
                jh5 jh5Var = (jh5) obj;
                jh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jh5Var.d();
                break;
            case 19:
                jj5 jj5Var = (jj5) obj;
                mf0 mf0Var = jj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = jj5Var.I ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                mf0Var.setScaleX(f4);
                mf0Var.setScaleY(f4);
                if (!jj5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                jj5Var.J = floatValue5;
                jj5Var.invalidate();
                break;
            case 20:
                um5 um5Var = (um5) obj;
                um5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                um5Var.invalidate();
                break;
            case 21:
                ju5 ju5Var = (ju5) obj;
                ju5Var.getClass();
                ju5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 22:
                wz5 wz5Var = (wz5) obj;
                wz5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wz5Var.b.invalidate();
                break;
            case 23:
                wz5 wz5Var2 = ((vz5) obj).e;
                wz5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                wz5Var2.b.invalidate();
                break;
            case 24:
                ((o06) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 25:
                s06 s06Var = (s06) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o06 o06Var = s06Var.E;
                if (o06Var != null) {
                    o06Var.setProgress(floatValue6);
                }
                s06Var.y(floatValue6);
                break;
            case 26:
                z26 z26Var = (z26) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z26Var.s = floatValue7;
                z26Var.d(floatValue7);
                break;
            case 27:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.p0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue8 < 0.5f ? (floatValue8 / 0.5f) * (-7.0f) : (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 28:
                lf6 lf6Var = (lf6) obj;
                lf6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lf6Var.invalidateSelf();
                break;
            default:
                sd8 sd8Var = (sd8) obj;
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sd8Var.c.setAlpha(floatValue9);
                sd8Var.a.setAlpha(bm.U1(0.0f, 0.5f, floatValue9));
                sd8Var.invalidate();
                break;
        }
    }

    public /* synthetic */ md4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
