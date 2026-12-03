// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ht1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                it1 it1Var = (it1) obj;
                it1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                it1Var.invalidate();
                break;
            case 1:
                ((d02) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x22 x22Var = ((w12) obj).e;
                r12 r12Var = x22Var.B2;
                r12Var.setAlpha(1.0f - floatValue);
                x22Var.I2.setAlpha(floatValue);
                float M = floatValue * pl.M(36.0f);
                x22Var.J2 = M;
                r12Var.setTranslationY(M);
                break;
            case 3:
                r12 r12Var2 = (r12) obj;
                x22 x22Var2 = r12Var2.b;
                x22Var2.Z2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x22Var2.L1.invalidate();
                x22Var2.M1.invalidate();
                r12Var2.invalidate();
                break;
            case 4:
                ((s32) obj).T.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                ((q52) obj).l0(valueAnimator);
                break;
            case 6:
                n72 n72Var = (n72) obj;
                n72Var.getClass();
                n72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n72Var.O.z.invalidate();
                break;
            case 7:
                ((k92) obj).i0(valueAnimator);
                break;
            case 8:
                qc2 qc2Var = (qc2) obj;
                cw1 cw1Var = qc2Var.F;
                if (cw1Var == null) {
                    qc2Var.G.invalidate();
                    break;
                } else {
                    cw1Var.P7();
                    if (cw1Var.b9 != null) {
                        cw1Var.fragmentView.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                md2 md2Var = (md2) obj;
                md2Var.ca = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                md2Var.invalidate();
                break;
            case 10:
                hf2 hf2Var = (hf2) obj;
                hf2Var.getClass();
                hf2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = hf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    break;
                }
                break;
            case 11:
                kf2 kf2Var = (kf2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kf2Var.d = floatValue2;
                kf2Var.setShown(floatValue2);
                kf2Var.a(false);
                break;
            case 12:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mf2 mf2Var = ((nf2) obj).b;
                if (mf2Var != null) {
                    mf2Var.setAlpha(floatValue3);
                    break;
                }
                break;
            case 13:
                fg2 fg2Var = (fg2) obj;
                fg2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fg2Var.y1.setTranslationY((-pl.M(7.0f)) * fg2Var.V1);
                break;
            case 14:
                fm2 fm2Var = (fm2) obj;
                fm2Var.getClass();
                fm2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fm2Var.invalidate();
                if (fm2Var.getParent() != null) {
                    ((ViewGroup) fm2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 15:
                pl2 pl2Var = (pl2) obj;
                pl2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                pl2Var.invalidate();
                if (pl2Var.getParent() != null) {
                    ((ViewGroup) pl2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 16:
                wm2 wm2Var = (wm2) obj;
                wm2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wm2Var.a.invalidate();
                break;
            case 17:
                to2 to2Var = (to2) obj;
                to2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                to2Var.invalidate();
                break;
            case 18:
                b03 b03Var = (b03) obj;
                b03Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = b03Var.G;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 19:
                ni3 ni3Var = (ni3) obj;
                ni3Var.P.e = pl.T1(0.0f, 1.0f - ni3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ni3Var.invalidate();
                break;
            case 20:
                ((ol3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                ((xn3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 22:
                p04 p04Var = (p04) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p04Var.z1 = floatValue4;
                p04Var.m1.setAlpha(floatValue4);
                p04Var.q1.setAlpha(p04Var.z1);
                p04Var.r1.setAlpha(p04Var.z1);
                p04Var.b.invalidate();
                break;
            case 23:
                i04 i04Var = (i04) obj;
                i04Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (i04Var.getParent() instanceof View) {
                    ((View) i04Var.getParent()).invalidate();
                    break;
                }
                break;
            case 24:
                l04 l04Var = (l04) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l04Var.w = floatValue5;
                TextView textView = l04Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - l04Var.w);
                textView.setAlpha(1.0f - l04Var.w);
                TextView textView2 = l04Var.d;
                textView2.setScaleX(l04Var.w);
                textView2.setScaleY(l04Var.w);
                textView2.setAlpha(l04Var.w);
                break;
            case 25:
                y04 y04Var = (y04) obj;
                y04Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y04Var.d();
                break;
            case 26:
                a14 a14Var = (a14) obj;
                a14Var.getClass();
                a14Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a14Var.invalidate();
                a14Var.requestLayout();
                a14Var.c();
                a14Var.s.b.invalidate();
                break;
            case 27:
                b44 b44Var = (b44) obj;
                b44Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b44Var.invalidate();
                break;
            case 28:
                g44 g44Var = (g44) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g44Var.x = floatValue6;
                View view2 = g44Var.w;
                if (view2 == null) {
                    fu fuVar = g44Var.s;
                    if (fuVar != null) {
                        fuVar.invalidate();
                        break;
                    }
                } else {
                    view2.setAlpha(floatValue6);
                    break;
                }
                break;
            default:
                vb4 vb4Var = (vb4) obj;
                vb4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vb4Var.b();
                vb4Var.invalidate();
                break;
        }
    }
}
