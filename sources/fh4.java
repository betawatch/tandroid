// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fh4(w66 w66Var, RectF rectF) {
        this.a = (byte) 28;
        this.b = w66Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                ph4 ph4Var = (ph4) obj;
                ph4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ph4Var.requestLayout();
                ph4Var.invalidate();
                break;
            case 1:
                hh4 hh4Var = (hh4) obj;
                hh4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hh4Var.invalidate();
                break;
            case 2:
                ei4 ei4Var = (ei4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ei4Var.getChildCount()) {
                    ei4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 3:
                ei4 ei4Var2 = (ei4) ((xh4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ei4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ei4Var2.getChildCount()) {
                    ei4Var2.getChildAt(i).setAlpha(min);
                    ei4Var2.getChildAt(i).setTranslationY((1.0f - ei4Var2.L) * an.M(6.0f));
                    i++;
                }
                ei4Var2.requestLayout();
                break;
            case 4:
                zh4 zh4Var = (zh4) obj;
                zh4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh4Var.b();
                zh4Var.invalidate();
                break;
            case 5:
                sn4 sn4Var = (sn4) obj;
                sn4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sn4Var.invalidate();
                break;
            case 6:
                ((ro4) obj).f(valueAnimator);
                break;
            case 7:
                ro4 ro4Var = ((jo4) obj).F;
                ro4Var.J.invalidate();
                ro4Var.invalidate();
                break;
            case 8:
                sp4 sp4Var = (sp4) obj;
                sp4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = sp4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = sp4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 9:
                ft4 ft4Var = (ft4) obj;
                ft4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ft4Var.i();
                break;
            case 10:
                gt4 gt4Var = (gt4) obj;
                gt4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gt4Var.invalidate();
                break;
            case 11:
                ((lu4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                ((k35) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                ((c65) obj).E0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 14:
                u55 u55Var = (u55) obj;
                u55Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u55Var.invalidate();
                break;
            case 15:
                j65 j65Var = (j65) obj;
                j65Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j65Var.invalidateSelf();
                break;
            case 16:
                w65 w65Var = (w65) obj;
                w65Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w65Var.invalidate();
                ap4 ap4Var = w65Var.x;
                if (ap4Var != null) {
                    ap4Var.run();
                    break;
                }
                break;
            case 17:
                nl5 nl5Var = (nl5) obj;
                nl5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nl5Var.F1(true);
                nl5Var.n1.invalidate();
                nl5Var.I1.invalidate();
                break;
            case 18:
                al5 al5Var = (al5) obj;
                al5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                al5Var.a.invalidate();
                break;
            case 19:
                dl5 dl5Var = (dl5) obj;
                dl5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nl5 nl5Var2 = dl5Var.L;
                nl5Var2.I1.invalidate();
                nl5Var2.S3.invalidate();
                nl5Var2.b.invalidate();
                nl5Var2.B1();
                break;
            case 20:
                um5 um5Var = (um5) obj;
                sm5 sm5Var = um5Var.a;
                if (!um5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    um5Var.g0 = floatValue4;
                    um5Var.Z.setPinnedProgress(floatValue4);
                    sm5Var.setScaleX(1.0f - (um5Var.g0 * 0.6f));
                    sm5Var.setScaleY(1.0f - (um5Var.g0 * 0.6f));
                    if (um5Var.b0) {
                        um5Var.j();
                        break;
                    }
                }
                break;
            case 21:
                bn5 bn5Var = (bn5) obj;
                bn5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bn5Var.d();
                break;
            case 22:
                bp5 bp5Var = (bp5) obj;
                vg0 vg0Var = bp5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = bp5Var.L ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                vg0Var.setScaleX(f4);
                vg0Var.setScaleY(f4);
                if (!bp5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                bp5Var.M = floatValue5;
                bp5Var.invalidate();
                break;
            case 23:
                ls5 ls5Var = (ls5) obj;
                ls5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ls5Var.invalidate();
                break;
            case 24:
                d06 d06Var = (d06) obj;
                d06Var.getClass();
                d06Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 25:
                a66 a66Var = (a66) obj;
                a66Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a66Var.b.invalidate();
                break;
            case 26:
                a66 a66Var2 = ((z56) obj).e;
                a66Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                a66Var2.b.invalidate();
                break;
            case 27:
                ((s66) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                w66 w66Var = (w66) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s66 s66Var = w66Var.E;
                if (s66Var != null) {
                    s66Var.setProgress(floatValue6);
                }
                w66Var.y(floatValue6);
                break;
            default:
                f96 f96Var = (f96) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f96Var.s = floatValue7;
                f96Var.d(floatValue7);
                break;
        }
    }

    public /* synthetic */ fh4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
