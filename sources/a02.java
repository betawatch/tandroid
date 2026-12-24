// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a02 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a02(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((b02) obj).g0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 1:
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u22 u22Var = ((t12) obj).e;
                o12 o12Var = u22Var.B2;
                o12Var.setAlpha(1.0f - floatValue);
                u22Var.I2.setAlpha(floatValue);
                float M = floatValue * bm.M(36.0f);
                u22Var.J2 = M;
                o12Var.setTranslationY(M);
                break;
            case 2:
                o12 o12Var2 = (o12) obj;
                u22 u22Var2 = o12Var2.b;
                u22Var2.Z2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u22Var2.L1.invalidate();
                u22Var2.M1.invalidate();
                o12Var2.invalidate();
                break;
            case 3:
                ((p32) obj).T.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 4:
                ((o52) obj).l0(valueAnimator);
                break;
            case 5:
                n72 n72Var = (n72) obj;
                n72Var.getClass();
                n72Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n72Var.O.z.invalidate();
                break;
            case 6:
                ((l92) obj).i0(valueAnimator);
                break;
            case 7:
                bd2 bd2Var = (bd2) obj;
                zv1 zv1Var = bd2Var.F;
                if (zv1Var == null) {
                    bd2Var.G.invalidate();
                    break;
                } else {
                    zv1Var.N7();
                    if (zv1Var.d9 != null) {
                        zv1Var.fragmentView.invalidate();
                        break;
                    }
                }
                break;
            case 8:
                yd2 yd2Var = (yd2) obj;
                yd2Var.ea = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yd2Var.invalidate();
                break;
            case 9:
                xf2 xf2Var = (xf2) obj;
                xf2Var.getClass();
                xf2Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = xf2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    break;
                }
                break;
            case 10:
                ag2 ag2Var = (ag2) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ag2Var.d = floatValue2;
                ag2Var.setShown(floatValue2);
                ag2Var.a(false);
                break;
            case 11:
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cg2 cg2Var = ((dg2) obj).b;
                if (cg2Var != null) {
                    cg2Var.setAlpha(floatValue3);
                    break;
                }
                break;
            case 12:
                vg2 vg2Var = (vg2) obj;
                vg2Var.V1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vg2Var.y1.setTranslationY((-bm.M(7.0f)) * vg2Var.V1);
                break;
            case 13:
                ym2 ym2Var = (ym2) obj;
                ym2Var.getClass();
                ym2Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ym2Var.invalidate();
                if (ym2Var.getParent() != null) {
                    ((ViewGroup) ym2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 14:
                jm2 jm2Var = (jm2) obj;
                jm2Var.W1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jm2Var.invalidate();
                if (jm2Var.getParent() != null) {
                    ((ViewGroup) jm2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 15:
                on2 on2Var = (on2) obj;
                on2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                on2Var.a.invalidate();
                break;
            case 16:
                mp2 mp2Var = (mp2) obj;
                mp2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                mp2Var.invalidate();
                break;
            case 17:
                r03 r03Var = (r03) obj;
                r03Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = r03Var.F;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 18:
                jj3 jj3Var = (jj3) obj;
                jj3Var.P.e = bm.V1(0.0f, 1.0f - jj3Var.c0.e0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                jj3Var.invalidate();
                break;
            case 19:
                ((km3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                ((so3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 21:
                l14 l14Var = (l14) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l14Var.z1 = floatValue4;
                l14Var.m1.setAlpha(floatValue4);
                l14Var.q1.setAlpha(l14Var.z1);
                l14Var.r1.setAlpha(l14Var.z1);
                l14Var.b.invalidate();
                break;
            case 22:
                e14 e14Var = (e14) obj;
                e14Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (e14Var.getParent() instanceof View) {
                    ((View) e14Var.getParent()).invalidate();
                    break;
                }
                break;
            case 23:
                h14 h14Var = (h14) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h14Var.w = floatValue5;
                TextView textView = h14Var.c;
                textView.setScaleX(1.0f - floatValue5);
                textView.setScaleY(1.0f - h14Var.w);
                textView.setAlpha(1.0f - h14Var.w);
                TextView textView2 = h14Var.d;
                textView2.setScaleX(h14Var.w);
                textView2.setScaleY(h14Var.w);
                textView2.setAlpha(h14Var.w);
                break;
            case 24:
                u14 u14Var = (u14) obj;
                u14Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u14Var.d();
                break;
            case 25:
                w14 w14Var = (w14) obj;
                w14Var.getClass();
                w14Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w14Var.invalidate();
                w14Var.requestLayout();
                w14Var.c();
                w14Var.s.b.invalidate();
                break;
            case 26:
                w44 w44Var = (w44) obj;
                w44Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w44Var.invalidate();
                break;
            case 27:
                b54 b54Var = (b54) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b54Var.x = floatValue6;
                View view2 = b54Var.w;
                if (view2 == null) {
                    k9a k9aVar = b54Var.s;
                    if (k9aVar != null) {
                        k9aVar.invalidate();
                        break;
                    }
                } else {
                    view2.setAlpha(floatValue6);
                    break;
                }
                break;
            case 28:
                cd4 cd4Var = (cd4) obj;
                cd4Var.m0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                cd4Var.requestLayout();
                cd4Var.invalidate();
                break;
            default:
                uc4 uc4Var = (uc4) obj;
                uc4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uc4Var.invalidate();
                break;
        }
    }
}
