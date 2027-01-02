// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ds1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                es1 es1Var = (es1) obj;
                es1Var.setBubbleOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                es1Var.invalidate();
                break;
            case 1:
                ny1 ny1Var = (ny1) obj;
                ny1Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float interpolation = q33.g.getInterpolation(Utilities.i((floatValue - 60.0f) / 170.0f, 1.0f, 0.0f));
                float i = Utilities.i((floatValue - 650.0f) / 200.0f, 1.0f, 0.0f);
                ny1Var.w = interpolation;
                ny1Var.x = i;
                ny1Var.invalidate();
                break;
            case 2:
                ((oy1) obj).j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 3:
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f12 f12Var = (f12) ((w80) obj).e;
                c02 c02Var = f12Var.E2;
                c02Var.setAlpha(1.0f - floatValue2);
                f12Var.L2.setAlpha(floatValue2);
                float M = floatValue2 * pm.M(36.0f);
                f12Var.M2 = M;
                c02Var.setTranslationY(M);
                break;
            case 4:
                c02 c02Var2 = (c02) obj;
                f12 f12Var2 = c02Var2.b;
                f12Var2.c3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f12Var2.O1.invalidate();
                f12Var2.P1.invalidate();
                c02Var2.invalidate();
                break;
            case 5:
                ((z12) obj).W.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                ((w32) obj).m0(valueAnimator);
                break;
            case 7:
                u52 u52Var = (u52) obj;
                u52Var.getClass();
                u52Var.l = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u52Var.O.z.invalidate();
                break;
            case 8:
                ((k72) obj).j0(valueAnimator);
                break;
            case 9:
                oa2 oa2Var = (oa2) obj;
                ku1 ku1Var = oa2Var.F;
                if (ku1Var == null) {
                    oa2Var.G.invalidate();
                    break;
                } else {
                    ku1Var.Y7();
                    if (ku1Var.i9 != null) {
                        ku1Var.fragmentView.invalidate();
                        break;
                    }
                }
                break;
            case 10:
                nb2 nb2Var = (nb2) obj;
                nb2Var.ya = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nb2Var.invalidate();
                break;
            case 11:
                hd2 hd2Var = (hd2) obj;
                hd2Var.getClass();
                hd2Var.N = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                FrameLayout frameLayout = hd2Var.e;
                if (frameLayout != null) {
                    frameLayout.invalidate();
                    break;
                }
                break;
            case 12:
                kd2 kd2Var = (kd2) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kd2Var.d = floatValue3;
                kd2Var.setShown(floatValue3);
                kd2Var.a(false);
                break;
            case 13:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                md2 md2Var = ((nd2) obj).b;
                if (md2Var != null) {
                    md2Var.setAlpha(floatValue4);
                    break;
                }
                break;
            case 14:
                be2 be2Var = (be2) obj;
                be2Var.Y1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                be2Var.B1.setTranslationY((-pm.M(7.0f)) * be2Var.Y1);
                break;
            case 15:
                zj2 zj2Var = (zj2) obj;
                zj2Var.getClass();
                zj2Var.a2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zj2Var.invalidate();
                if (zj2Var.getParent() != null) {
                    ((ViewGroup) zj2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 16:
                kj2 kj2Var = (kj2) obj;
                kj2Var.Z1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kj2Var.invalidate();
                if (kj2Var.getParent() != null) {
                    ((ViewGroup) kj2Var.getParent()).invalidate();
                    break;
                }
                break;
            case 17:
                qk2 qk2Var = (qk2) obj;
                qk2Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qk2Var.a.invalidate();
                break;
            case 18:
                pm2 pm2Var = (pm2) obj;
                pm2Var.h = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                pm2Var.invalidate();
                break;
            case 19:
                lx2 lx2Var = (lx2) obj;
                lx2Var.k = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = lx2Var.F;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 20:
                fh3 fh3Var = (fh3) obj;
                fh3Var.S.e = pm.V1(0.0f, 1.0f - fh3Var.f0.h0, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                fh3Var.invalidate();
                break;
            case 21:
                ((zj3) obj).setViewsOffset(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                ((gm3) obj).a.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 23:
                wy3 wy3Var = (wy3) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wy3Var.C1 = floatValue5;
                wy3Var.p1.setAlpha(floatValue5);
                wy3Var.t1.setAlpha(wy3Var.C1);
                wy3Var.u1.setAlpha(wy3Var.C1);
                wy3Var.b.invalidate();
                break;
            case 24:
                qy3 qy3Var = (qy3) obj;
                qy3Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (qy3Var.getParent() instanceof View) {
                    ((View) qy3Var.getParent()).invalidate();
                    break;
                }
                break;
            case 25:
                sy3 sy3Var = (sy3) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sy3Var.w = floatValue6;
                TextView textView = sy3Var.c;
                textView.setScaleX(1.0f - floatValue6);
                textView.setScaleY(1.0f - sy3Var.w);
                textView.setAlpha(1.0f - sy3Var.w);
                TextView textView2 = sy3Var.d;
                textView2.setScaleX(sy3Var.w);
                textView2.setScaleY(sy3Var.w);
                textView2.setAlpha(sy3Var.w);
                break;
            case 26:
                ez3 ez3Var = (ez3) obj;
                ez3Var.K = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ez3Var.d();
                break;
            case 27:
                gz3 gz3Var = (gz3) obj;
                gz3Var.getClass();
                gz3Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gz3Var.invalidate();
                gz3Var.requestLayout();
                gz3Var.c();
                gz3Var.s.b.invalidate();
                break;
            case 28:
                o14 o14Var = (o14) obj;
                o14Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o14Var.invalidate();
                break;
            default:
                yz3 yz3Var = (yz3) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz3Var.x = floatValue7;
                View view2 = yz3Var.w;
                if (view2 == null) {
                    ey9 ey9Var = yz3Var.s;
                    if (ey9Var != null) {
                        ey9Var.invalidate();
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
