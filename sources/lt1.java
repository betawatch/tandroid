// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lt1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                mt1 mt1Var = (mt1) obj;
                mt1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                mt1Var.invalidate();
                break;
            case 1:
                ((h02) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b32 b32Var = ((a22) obj).e;
                v12 v12Var = b32Var.B2;
                v12Var.setAlpha(1.0f - floatValue);
                b32Var.I2.setAlpha(floatValue);
                float M = floatValue * ul.M(36.0f);
                b32Var.J2 = M;
                v12Var.setTranslationY(M);
                break;
            case 3:
                v12 v12Var2 = (v12) obj;
                b32 b32Var2 = v12Var2.b;
                b32Var2.Z2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b32Var2.L1.invalidate();
                b32Var2.M1.invalidate();
                v12Var2.invalidate();
                break;
            case 4:
                ((w32) obj).T.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                ((u52) obj).l0(valueAnimator);
                break;
            case 6:
                r72 r72Var = (r72) obj;
                r72Var.getClass();
                r72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r72Var.O.z.invalidate();
                break;
            case 7:
                ((o92) obj).i0(valueAnimator);
                break;
            case 8:
                uc2 uc2Var = (uc2) obj;
                gw1 gw1Var = uc2Var.F;
                if (gw1Var == null) {
                    uc2Var.G.invalidate();
                    break;
                } else {
                    gw1Var.P7();
                    if (gw1Var.b9 != null) {
                        gw1Var.fragmentView.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                qd2 qd2Var = (qd2) obj;
                qd2Var.ba = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qd2Var.invalidate();
                break;
            case 10:
                lf2 lf2Var = (lf2) obj;
                lf2Var.getClass();
                lf2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = lf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    break;
                }
                break;
            case 11:
                of2 of2Var = (of2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                of2Var.d = floatValue2;
                of2Var.setShown(floatValue2);
                of2Var.a(false);
                break;
            case 12:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qf2 qf2Var = ((rf2) obj).b;
                if (qf2Var != null) {
                    qf2Var.setAlpha(floatValue3);
                    break;
                }
                break;
            case 13:
                jg2 jg2Var = (jg2) obj;
                jg2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jg2Var.y1.setTranslationY((-ul.M(7.0f)) * jg2Var.V1);
                break;
            case 14:
                jm2 jm2Var = (jm2) obj;
                jm2Var.getClass();
                jm2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm2Var.invalidate();
                if (jm2Var.getParent() != null) {
                    ((ViewGroup) jm2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 15:
                tl2 tl2Var = (tl2) obj;
                tl2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl2Var.invalidate();
                if (tl2Var.getParent() != null) {
                    ((ViewGroup) tl2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 16:
                zm2 zm2Var = (zm2) obj;
                zm2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zm2Var.a.invalidate();
                break;
            case 17:
                xo2 xo2Var = (xo2) obj;
                xo2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                xo2Var.invalidate();
                break;
            case 18:
                f03 f03Var = (f03) obj;
                f03Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = f03Var.G;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 19:
                si3 si3Var = (si3) obj;
                si3Var.P.e = ul.T1(0.0f, 1.0f - si3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                si3Var.invalidate();
                break;
            case 20:
                ((tl3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                ((co3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 22:
                t04 t04Var = (t04) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t04Var.z1 = floatValue4;
                t04Var.m1.setAlpha(floatValue4);
                t04Var.q1.setAlpha(t04Var.z1);
                t04Var.r1.setAlpha(t04Var.z1);
                t04Var.b.invalidate();
                break;
            case 23:
                m04 m04Var = (m04) obj;
                m04Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (m04Var.getParent() instanceof View) {
                    ((View) m04Var.getParent()).invalidate();
                    break;
                }
                break;
            case 24:
                p04 p04Var = (p04) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p04Var.w = floatValue5;
                TextView textView = p04Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - p04Var.w);
                textView.setAlpha(1.0f - p04Var.w);
                TextView textView2 = p04Var.d;
                textView2.setScaleX(p04Var.w);
                textView2.setScaleY(p04Var.w);
                textView2.setAlpha(p04Var.w);
                break;
            case 25:
                c14 c14Var = (c14) obj;
                c14Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c14Var.d();
                break;
            case 26:
                e14 e14Var = (e14) obj;
                e14Var.getClass();
                e14Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e14Var.invalidate();
                e14Var.requestLayout();
                e14Var.c();
                e14Var.s.b.invalidate();
                break;
            case 27:
                f44 f44Var = (f44) obj;
                f44Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f44Var.invalidate();
                break;
            case 28:
                k44 k44Var = (k44) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k44Var.x = floatValue6;
                View view2 = k44Var.w;
                if (view2 == null) {
                    ku kuVar = k44Var.s;
                    if (kuVar != null) {
                        kuVar.invalidate();
                        break;
                    }
                } else {
                    view2.setAlpha(floatValue6);
                    break;
                }
                break;
            default:
                mc4 mc4Var = (mc4) obj;
                mc4Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mc4Var.requestLayout();
                mc4Var.invalidate();
                break;
        }
    }
}
