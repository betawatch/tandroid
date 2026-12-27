// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uu1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uu1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                vu1 vu1Var = (vu1) obj;
                vu1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                vu1Var.invalidate();
                break;
            case 1:
                x12 x12Var = (x12) obj;
                x12Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = c93.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                x12Var.w = interpolation;
                x12Var.x = i;
                x12Var.invalidate();
                break;
            case 2:
                ((y12) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s42 s42Var = ((r32) obj).e;
                m32 m32Var = s42Var.E2;
                m32Var.setAlpha(1.0f - floatValue2);
                s42Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * an.M(36.0f);
                s42Var.M2 = M;
                m32Var.setTranslationY(M);
                break;
            case 4:
                m32 m32Var2 = (m32) obj;
                s42 s42Var2 = m32Var2.b;
                s42Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s42Var2.O1.invalidate();
                s42Var2.P1.invalidate();
                m32Var2.invalidate();
                break;
            case 5:
                ((m52) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                ((l72) obj).m0(valueAnimator);
                break;
            case 7:
                k92 k92Var = (k92) obj;
                k92Var.getClass();
                k92Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k92Var.O.z.invalidate();
                break;
            case 8:
                ((hb2) obj).j0(valueAnimator);
                break;
            case 9:
                xe2 xe2Var = (xe2) obj;
                qx1 qx1Var = xe2Var.F;
                if (qx1Var == null) {
                    xe2Var.G.invalidate();
                    break;
                } else {
                    qx1Var.Y7();
                    if (qx1Var.i9 != null) {
                        qx1Var.fragmentView.invalidate();
                        break;
                    }
                }
                break;
            case 10:
                vf2 vf2Var = (vf2) obj;
                vf2Var.la = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vf2Var.invalidate();
                break;
            case 11:
                th2 th2Var = (th2) obj;
                th2Var.getClass();
                th2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = th2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    break;
                }
                break;
            case 12:
                wh2 wh2Var = (wh2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wh2Var.d = floatValue3;
                wh2Var.setShown(floatValue3);
                wh2Var.a(false);
                break;
            case 13:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yh2 yh2Var = ((zh2) obj).b;
                if (yh2Var != null) {
                    yh2Var.setAlpha(floatValue4);
                    break;
                }
                break;
            case 14:
                si2 si2Var = (si2) obj;
                si2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                si2Var.B1.setTranslationY((-an.M(7.0f)) * si2Var.Y1);
                break;
            case 15:
                vo2 vo2Var = (vo2) obj;
                vo2Var.getClass();
                vo2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vo2Var.invalidate();
                if (vo2Var.getParent() != null) {
                    ((ViewGroup) vo2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 16:
                go2 go2Var = (go2) obj;
                go2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                go2Var.invalidate();
                if (go2Var.getParent() != null) {
                    ((ViewGroup) go2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 17:
                mp2 mp2Var = (mp2) obj;
                mp2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mp2Var.a.invalidate();
                break;
            case 18:
                mr2 mr2Var = (mr2) obj;
                mr2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mr2Var.invalidate();
                break;
            case 19:
                s23 s23Var = (s23) obj;
                s23Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = s23Var.F;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 20:
                vm3 vm3Var = (vm3) obj;
                vm3Var.S.e = an.V1(0.0f, 1.0f - vm3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                vm3Var.invalidate();
                break;
            case 21:
                ((up3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                ((ds3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 23:
                h54 h54Var = (h54) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h54Var.C1 = floatValue5;
                h54Var.p1.setAlpha(floatValue5);
                h54Var.t1.setAlpha(h54Var.C1);
                h54Var.u1.setAlpha(h54Var.C1);
                h54Var.b.invalidate();
                break;
            case 24:
                a54 a54Var = (a54) obj;
                a54Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (a54Var.getParent() instanceof View) {
                    ((View) a54Var.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                d54 d54Var = (d54) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d54Var.w = floatValue6;
                TextView textView = d54Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - d54Var.w);
                textView.setAlpha(1.0f - d54Var.w);
                TextView textView2 = d54Var.d;
                textView2.setScaleX(d54Var.w);
                textView2.setScaleY(d54Var.w);
                textView2.setAlpha(d54Var.w);
                break;
            case 26:
                q54 q54Var = (q54) obj;
                q54Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q54Var.d();
                break;
            case 27:
                s54 s54Var = (s54) obj;
                s54Var.getClass();
                s54Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s54Var.invalidate();
                s54Var.requestLayout();
                s54Var.c();
                s54Var.s.b.invalidate();
                break;
            case 28:
                r84 r84Var = (r84) obj;
                r84Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r84Var.invalidate();
                break;
            default:
                w84 w84Var = (w84) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w84Var.x = floatValue7;
                View view2 = w84Var.w;
                if (view2 == null) {
                    qfa qfaVar = w84Var.s;
                    if (qfaVar != null) {
                        qfaVar.invalidate();
                        break;
                    }
                } else {
                    view2.setAlpha(floatValue7);
                    break;
                }
                break;
        }
    }
}
