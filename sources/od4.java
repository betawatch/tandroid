// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class od4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ od4(h16 h16Var, RectF rectF) {
        this.a = (byte) 28;
        this.b = h16Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                yd4 yd4Var = (yd4) obj;
                yd4Var.p0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yd4Var.requestLayout();
                yd4Var.invalidate();
                break;
            case 1:
                qd4 qd4Var = (qd4) obj;
                qd4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd4Var.invalidate();
                break;
            case 2:
                ne4 ne4Var = (ne4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < ne4Var.getChildCount()) {
                    ne4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 3:
                ne4 ne4Var2 = (ne4) ((ge4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ne4Var2.L = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < ne4Var2.getChildCount()) {
                    ne4Var2.getChildAt(i).setAlpha(min);
                    ne4Var2.getChildAt(i).setTranslationY((1.0f - ne4Var2.L) * nm.M(6.0f));
                    i++;
                }
                ne4Var2.requestLayout();
                break;
            case 4:
                ie4 ie4Var = (ie4) obj;
                ie4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ie4Var.b();
                ie4Var.invalidate();
                break;
            case 5:
                ck4 ck4Var = (ck4) obj;
                ck4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ck4Var.invalidate();
                break;
            case 6:
                ((cl4) obj).f(valueAnimator);
                break;
            case 7:
                cl4 cl4Var = ((tk4) obj).F;
                cl4Var.J.invalidate();
                cl4Var.invalidate();
                break;
            case 8:
                am4 am4Var = (am4) obj;
                am4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = am4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = am4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 9:
                jp4 jp4Var = (jp4) obj;
                jp4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jp4Var.i();
                break;
            case 10:
                kp4 kp4Var = (kp4) obj;
                kp4Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kp4Var.invalidate();
                break;
            case 11:
                ((pq4) obj).p.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                ((lz4) obj).k1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                ((c25) obj).E0(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 14:
                v15 v15Var = (v15) obj;
                v15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v15Var.invalidate();
                break;
            case 15:
                k25 k25Var = (k25) obj;
                k25Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k25Var.invalidateSelf();
                break;
            case 16:
                x25 x25Var = (x25) obj;
                x25Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x25Var.invalidate();
                al4 al4Var = x25Var.x;
                if (al4Var != null) {
                    al4Var.run();
                    break;
                }
                break;
            case 17:
                og5 og5Var = (og5) obj;
                og5Var.N2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                og5Var.F1(true);
                og5Var.n1.invalidate();
                og5Var.I1.invalidate();
                break;
            case 18:
                bg5 bg5Var = (bg5) obj;
                bg5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bg5Var.a.invalidate();
                break;
            case 19:
                eg5 eg5Var = (eg5) obj;
                eg5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                og5 og5Var2 = eg5Var.L;
                og5Var2.I1.invalidate();
                og5Var2.S3.invalidate();
                og5Var2.b.invalidate();
                og5Var2.B1();
                break;
            case 20:
                th5 th5Var = (th5) obj;
                rh5 rh5Var = th5Var.a;
                if (!th5Var.K) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    th5Var.g0 = floatValue4;
                    th5Var.Z.setPinnedProgress(floatValue4);
                    rh5Var.setScaleX(1.0f - (th5Var.g0 * 0.6f));
                    rh5Var.setScaleY(1.0f - (th5Var.g0 * 0.6f));
                    if (th5Var.b0) {
                        th5Var.j();
                        break;
                    }
                }
                break;
            case 21:
                zh5 zh5Var = (zh5) obj;
                zh5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zh5Var.d();
                break;
            case 22:
                sj5 sj5Var = (sj5) obj;
                cg0 cg0Var = sj5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = sj5Var.L ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                cg0Var.setScaleX(f4);
                cg0Var.setScaleY(f4);
                if (!sj5Var.L) {
                    floatValue5 = 1.0f - floatValue5;
                }
                sj5Var.M = floatValue5;
                sj5Var.invalidate();
                break;
            case 23:
                an5 an5Var = (an5) obj;
                an5Var.D0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                an5Var.invalidate();
                break;
            case 24:
                ru5 ru5Var = (ru5) obj;
                ru5Var.getClass();
                ru5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 25:
                l06 l06Var = (l06) obj;
                l06Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l06Var.b.invalidate();
                break;
            case 26:
                l06 l06Var2 = ((k06) obj).e;
                l06Var2.d2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                l06Var2.b.invalidate();
                break;
            case 27:
                ((d16) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 28:
                h16 h16Var = (h16) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d16 d16Var = h16Var.E;
                if (d16Var != null) {
                    d16Var.setProgress(floatValue6);
                }
                h16Var.y(floatValue6);
                break;
            default:
                l36 l36Var = (l36) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l36Var.s = floatValue7;
                l36Var.d(floatValue7);
                break;
        }
    }

    public /* synthetic */ od4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
