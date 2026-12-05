// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gt1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gt1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ht1 ht1Var = (ht1) obj;
                ht1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                ht1Var.invalidate();
                break;
            case 1:
                ((c02) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 2:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w22 w22Var = ((v12) obj).e;
                q12 q12Var = w22Var.B2;
                q12Var.setAlpha(1.0f - floatValue);
                w22Var.I2.setAlpha(floatValue);
                float M = floatValue * pl.M(36.0f);
                w22Var.J2 = M;
                q12Var.setTranslationY(M);
                break;
            case 3:
                q12 q12Var2 = (q12) obj;
                w22 w22Var2 = q12Var2.b;
                w22Var2.Z2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w22Var2.L1.invalidate();
                w22Var2.M1.invalidate();
                q12Var2.invalidate();
                break;
            case 4:
                ((r32) obj).T.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                ((p52) obj).l0(valueAnimator);
                break;
            case 6:
                m72 m72Var = (m72) obj;
                m72Var.getClass();
                m72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m72Var.O.z.invalidate();
                break;
            case 7:
                ((j92) obj).i0(valueAnimator);
                break;
            case 8:
                pc2 pc2Var = (pc2) obj;
                bw1 bw1Var = pc2Var.F;
                if (bw1Var == null) {
                    pc2Var.G.invalidate();
                    break;
                } else {
                    bw1Var.P7();
                    if (bw1Var.b9 != null) {
                        bw1Var.fragmentView.invalidate();
                        break;
                    }
                }
                break;
            case 9:
                ld2 ld2Var = (ld2) obj;
                ld2Var.ca = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld2Var.invalidate();
                break;
            case 10:
                gf2 gf2Var = (gf2) obj;
                gf2Var.getClass();
                gf2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = gf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    break;
                }
                break;
            case 11:
                jf2 jf2Var = (jf2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jf2Var.d = floatValue2;
                jf2Var.setShown(floatValue2);
                jf2Var.a(false);
                break;
            case 12:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lf2 lf2Var = ((mf2) obj).b;
                if (lf2Var != null) {
                    lf2Var.setAlpha(floatValue3);
                    break;
                }
                break;
            case 13:
                eg2 eg2Var = (eg2) obj;
                eg2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                eg2Var.y1.setTranslationY((-pl.M(7.0f)) * eg2Var.V1);
                break;
            case 14:
                em2 em2Var = (em2) obj;
                em2Var.getClass();
                em2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                em2Var.invalidate();
                if (em2Var.getParent() != null) {
                    ((ViewGroup) em2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 15:
                ol2 ol2Var = (ol2) obj;
                ol2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ol2Var.invalidate();
                if (ol2Var.getParent() != null) {
                    ((ViewGroup) ol2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 16:
                vm2 vm2Var = (vm2) obj;
                vm2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vm2Var.a.invalidate();
                break;
            case 17:
                to2 to2Var = (to2) obj;
                to2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                to2Var.invalidate();
                break;
            case 18:
                a03 a03Var = (a03) obj;
                a03Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = a03Var.G;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 19:
                mi3 mi3Var = (mi3) obj;
                mi3Var.P.e = pl.T1(0.0f, 1.0f - mi3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mi3Var.invalidate();
                break;
            case 20:
                ((nl3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                ((wn3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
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
                ic4 ic4Var = (ic4) obj;
                ic4Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic4Var.requestLayout();
                ic4Var.invalidate();
                break;
        }
    }
}
