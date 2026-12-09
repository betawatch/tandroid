// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ eq1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((n63) obj).a(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 1:
                qt1 qt1Var = (qt1) obj;
                qt1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                qt1Var.invalidate();
                break;
            case 2:
                ((l02) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 3:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f32 f32Var = ((e22) obj).e;
                z12 z12Var = f32Var.B2;
                z12Var.setAlpha(1.0f - floatValue);
                f32Var.I2.setAlpha(floatValue);
                float M = floatValue * bm.M(36.0f);
                f32Var.J2 = M;
                z12Var.setTranslationY(M);
                break;
            case 4:
                z12 z12Var2 = (z12) obj;
                f32 f32Var2 = z12Var2.b;
                f32Var2.Z2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f32Var2.L1.invalidate();
                f32Var2.M1.invalidate();
                z12Var2.invalidate();
                break;
            case 5:
                ((a42) obj).T.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                ((y52) obj).l0(valueAnimator);
                break;
            case 7:
                v72 v72Var = (v72) obj;
                v72Var.getClass();
                v72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                v72Var.O.z.invalidate();
                break;
            case 8:
                ((s92) obj).i0(valueAnimator);
                break;
            case 9:
                zc2 zc2Var = (zc2) obj;
                kw1 kw1Var = zc2Var.F;
                if (kw1Var == null) {
                    zc2Var.G.invalidate();
                    break;
                } else {
                    kw1Var.P7();
                    if (kw1Var.b9 != null) {
                        kw1Var.fragmentView.invalidate();
                        break;
                    }
                }
                break;
            case 10:
                vd2 vd2Var = (vd2) obj;
                vd2Var.ba = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vd2Var.invalidate();
                break;
            case 11:
                pf2 pf2Var = (pf2) obj;
                pf2Var.getClass();
                pf2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = pf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    break;
                }
                break;
            case 12:
                sf2 sf2Var = (sf2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sf2Var.d = floatValue2;
                sf2Var.setShown(floatValue2);
                sf2Var.a(false);
                break;
            case 13:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uf2 uf2Var = ((vf2) obj).b;
                if (uf2Var != null) {
                    uf2Var.setAlpha(floatValue3);
                    break;
                }
                break;
            case 14:
                ng2 ng2Var = (ng2) obj;
                ng2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ng2Var.y1.setTranslationY((-bm.M(7.0f)) * ng2Var.V1);
                break;
            case 15:
                nm2 nm2Var = (nm2) obj;
                nm2Var.getClass();
                nm2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nm2Var.invalidate();
                if (nm2Var.getParent() != null) {
                    ((ViewGroup) nm2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 16:
                xl2 xl2Var = (xl2) obj;
                xl2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xl2Var.invalidate();
                if (xl2Var.getParent() != null) {
                    ((ViewGroup) xl2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 17:
                en2 en2Var = (en2) obj;
                en2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                en2Var.a.invalidate();
                break;
            case 18:
                cp2 cp2Var = (cp2) obj;
                cp2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                cp2Var.invalidate();
                break;
            case 19:
                k03 k03Var = (k03) obj;
                k03Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = k03Var.G;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 20:
                yi3 yi3Var = (yi3) obj;
                yi3Var.P.e = bm.U1(0.0f, 1.0f - yi3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                yi3Var.invalidate();
                break;
            case 21:
                ((xl3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                ((fo3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 23:
                y04 y04Var = (y04) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                y04Var.z1 = floatValue4;
                y04Var.m1.setAlpha(floatValue4);
                y04Var.q1.setAlpha(y04Var.z1);
                y04Var.r1.setAlpha(y04Var.z1);
                y04Var.b.invalidate();
                break;
            case 24:
                r04 r04Var = (r04) obj;
                r04Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (r04Var.getParent() instanceof View) {
                    ((View) r04Var.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                u04 u04Var = (u04) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u04Var.w = floatValue5;
                TextView textView = u04Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - u04Var.w);
                textView.setAlpha(1.0f - u04Var.w);
                TextView textView2 = u04Var.d;
                textView2.setScaleX(u04Var.w);
                textView2.setScaleY(u04Var.w);
                textView2.setAlpha(u04Var.w);
                break;
            case 26:
                h14 h14Var = (h14) obj;
                h14Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h14Var.d();
                break;
            case 27:
                j14 j14Var = (j14) obj;
                j14Var.getClass();
                j14Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j14Var.invalidate();
                j14Var.requestLayout();
                j14Var.c();
                j14Var.s.b.invalidate();
                break;
            case 28:
                j44 j44Var = (j44) obj;
                j44Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j44Var.invalidate();
                break;
            default:
                o44 o44Var = (o44) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o44Var.x = floatValue6;
                View view2 = o44Var.w;
                if (view2 == null) {
                    pu puVar = o44Var.s;
                    if (puVar != null) {
                        puVar.invalidate();
                        break;
                    }
                } else {
                    view2.setAlpha(floatValue6);
                    break;
                }
                break;
        }
    }
}
