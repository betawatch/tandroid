// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nd4(g16 g16Var, RectF rectF) {
        this.a = (byte) 28;
        this.b = g16Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                xd4 xd4Var = (xd4) obj;
                xd4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xd4Var.requestLayout();
                xd4Var.invalidate();
                break;
            case 1:
                pd4 pd4Var = (pd4) obj;
                pd4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pd4Var.invalidate();
                break;
            case 2:
                me4 me4Var = (me4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < me4Var.getChildCount()) {
                    me4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 3:
                me4 me4Var2 = (me4) ((fe4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                me4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < me4Var2.getChildCount()) {
                    me4Var2.getChildAt(i).setAlpha(min);
                    me4Var2.getChildAt(i).setTranslationY((1.0f - me4Var2.L) * nm.M(6.0f));
                    i++;
                }
                me4Var2.requestLayout();
                break;
            case 4:
                he4 he4Var = (he4) obj;
                he4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                he4Var.b();
                he4Var.invalidate();
                break;
            case 5:
                bk4 bk4Var = (bk4) obj;
                bk4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bk4Var.invalidate();
                break;
            case 6:
                ((bl4) obj).f(valueAnimator);
                break;
            case 7:
                bl4 bl4Var = ((sk4) obj).F;
                bl4Var.J.invalidate();
                bl4Var.invalidate();
                break;
            case 8:
                zl4 zl4Var = (zl4) obj;
                zl4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = zl4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = zl4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 9:
                ip4 ip4Var = (ip4) obj;
                ip4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ip4Var.i();
                break;
            case 10:
                jp4 jp4Var = (jp4) obj;
                jp4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jp4Var.invalidate();
                break;
            case 11:
                ((oq4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                ((kz4) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                ((b25) obj).E0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 14:
                u15 u15Var = (u15) obj;
                u15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u15Var.invalidate();
                break;
            case 15:
                j25 j25Var = (j25) obj;
                j25Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j25Var.invalidateSelf();
                break;
            case 16:
                w25 w25Var = (w25) obj;
                w25Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w25Var.invalidate();
                zk4 zk4Var = w25Var.x;
                if (zk4Var != null) {
                    zk4Var.run();
                    break;
                }
                break;
            case 17:
                mg5 mg5Var = (mg5) obj;
                mg5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg5Var.F1(true);
                mg5Var.n1.invalidate();
                mg5Var.I1.invalidate();
                break;
            case 18:
                zf5 zf5Var = (zf5) obj;
                zf5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zf5Var.a.invalidate();
                break;
            case 19:
                cg5 cg5Var = (cg5) obj;
                cg5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg5 mg5Var2 = cg5Var.L;
                mg5Var2.I1.invalidate();
                mg5Var2.S3.invalidate();
                mg5Var2.b.invalidate();
                mg5Var2.B1();
                break;
            case 20:
                rh5 rh5Var = (rh5) obj;
                ph5 ph5Var = rh5Var.a;
                if (!rh5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    rh5Var.g0 = floatValue4;
                    rh5Var.Z.setPinnedProgress(floatValue4);
                    ph5Var.setScaleX(1.0f - (rh5Var.g0 * 0.6f));
                    ph5Var.setScaleY(1.0f - (rh5Var.g0 * 0.6f));
                    if (rh5Var.b0) {
                        rh5Var.j();
                        break;
                    }
                }
                break;
            case 21:
                xh5 xh5Var = (xh5) obj;
                xh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xh5Var.d();
                break;
            case 22:
                qj5 qj5Var = (qj5) obj;
                cg0 cg0Var = qj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = qj5Var.L ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                cg0Var.setScaleX(f4);
                cg0Var.setScaleY(f4);
                if (!qj5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                qj5Var.M = floatValue5;
                qj5Var.invalidate();
                break;
            case 23:
                ym5 ym5Var = (ym5) obj;
                ym5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ym5Var.invalidate();
                break;
            case 24:
                pu5 pu5Var = (pu5) obj;
                pu5Var.getClass();
                pu5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 25:
                k06 k06Var = (k06) obj;
                k06Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k06Var.b.invalidate();
                break;
            case 26:
                k06 k06Var2 = ((j06) obj).e;
                k06Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                k06Var2.b.invalidate();
                break;
            case 27:
                ((c16) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                g16 g16Var = (g16) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c16 c16Var = g16Var.E;
                if (c16Var != null) {
                    c16Var.setProgress(floatValue6);
                }
                g16Var.y(floatValue6);
                break;
            default:
                k36 k36Var = (k36) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k36Var.s = floatValue7;
                k36Var.d(floatValue7);
                break;
        }
    }

    public /* synthetic */ nd4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
