// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ah4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ah4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                kh4 kh4Var = ((ch4) obj).F;
                kh4Var.G.invalidate();
                kh4Var.invalidate();
                break;
            case 1:
                ji4 ji4Var = (ji4) obj;
                ji4Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = ji4Var.c;
                imageView.setAlpha(floatValue);
                float f = (floatValue * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = ji4Var.f;
                float f2 = 1.0f - floatValue;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 2:
                vl4 vl4Var = (vl4) obj;
                vl4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vl4Var.i();
                break;
            case 3:
                wl4 wl4Var = (wl4) obj;
                wl4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                wl4Var.invalidate();
                break;
            case 4:
                ((an4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 5:
                ((kv4) obj).l1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                db5 db5Var = (db5) obj;
                db5Var.O2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                db5Var.K1(true);
                db5Var.o1.invalidate();
                db5Var.J1.invalidate();
                break;
            case 7:
                qa5 qa5Var = (qa5) obj;
                qa5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qa5Var.a.invalidate();
                break;
            case 8:
                ta5 ta5Var = (ta5) obj;
                ta5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                db5 db5Var2 = ta5Var.L;
                db5Var2.J1.invalidate();
                db5Var2.T3.invalidate();
                db5Var2.b.invalidate();
                db5Var2.G1();
                break;
            case 9:
                mc5 mc5Var = (mc5) obj;
                kc5 kc5Var = mc5Var.a;
                if (!mc5Var.H) {
                    float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    mc5Var.d0 = floatValue2;
                    mc5Var.W.setPinnedProgress(floatValue2);
                    kc5Var.setScaleX(1.0f - (mc5Var.d0 * 0.6f));
                    kc5Var.setScaleY(1.0f - (mc5Var.d0 * 0.6f));
                    if (mc5Var.Y) {
                        mc5Var.j();
                        break;
                    }
                }
                break;
            case 10:
                tc5 tc5Var = (tc5) obj;
                tc5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc5Var.d();
                break;
            case 11:
                ue5 ue5Var = (ue5) obj;
                df0 df0Var = ue5Var.a;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = ue5Var.I ? 1.0f - (0.18f * floatValue3) : 0.82f + (0.18f * floatValue3);
                df0Var.setScaleX(f4);
                df0Var.setScaleY(f4);
                if (!ue5Var.I) {
                    floatValue3 = 1.0f - floatValue3;
                }
                ue5Var.J = floatValue3;
                ue5Var.invalidate();
                break;
            case 12:
                ei5 ei5Var = (ei5) obj;
                ei5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                ei5Var.invalidate();
                break;
            case 13:
                vp5 vp5Var = (vp5) obj;
                vp5Var.getClass();
                vp5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 14:
                gv5 gv5Var = (gv5) obj;
                gv5Var.b2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gv5Var.b.invalidate();
                break;
            case 15:
                gv5 gv5Var2 = ((fv5) obj).e;
                gv5Var2.e2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                gv5Var2.b.invalidate();
                break;
            case 16:
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xv5 xv5Var = ((bw5) obj).x;
                if (xv5Var != null) {
                    xv5Var.setProgress(floatValue4);
                    break;
                }
                break;
            case 17:
                ((xv5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 18:
                jy5 jy5Var = (jy5) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jy5Var.s = floatValue5;
                jy5Var.d(floatValue5);
                break;
            case 19:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i = LimitPreviewView.p0;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue6 < 0.5f ? (floatValue6 / 0.5f) * (-7.0f) : (1.0f - ((floatValue6 - 0.5f) / 0.5f)) * (-7.0f);
                break;
            case 20:
                ta6 ta6Var = (ta6) obj;
                ta6Var.d = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ta6Var.invalidateSelf();
                break;
            case 21:
                k78 k78Var = (k78) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k78Var.c.setAlpha(floatValue7);
                k78Var.a.setAlpha(hm.R1(0.0f, 0.5f, floatValue7));
                k78Var.invalidate();
                break;
            case 22:
                ((ob6) obj).invalidate();
                break;
            case 23:
                hb6 hb6Var = (hb6) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                Drawable drawable = hb6Var.e;
                if (drawable != null) {
                    drawable.setAlpha((int) (hm.R1(hb6Var.f, 1.0f, floatValue8) * 255.0f));
                    hb6Var.h.invalidate();
                    break;
                }
                break;
            case 24:
                float floatValue9 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hb6 hb6Var2 = (hb6) ((zb5) obj).b;
                Drawable drawable2 = hb6Var2.e;
                if (drawable2 != null) {
                    drawable2.setAlpha((int) (hm.R1(1.0f, hb6Var2.f, floatValue9) * 255.0f));
                    hb6Var2.h.invalidate();
                    break;
                }
                break;
            case 25:
                ((te6) obj).v0();
                break;
            case 26:
                ((qe8) obj).L.f0.invalidate();
                break;
            case 27:
                ((rl7) obj).invalidate();
                break;
            case 28:
                qo7 qo7Var = (qo7) obj;
                qo7Var.E = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo7Var.N0();
                break;
            default:
                wq7 wq7Var = (wq7) obj;
                wq7Var.f = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                wq7Var.invalidate();
                break;
        }
    }
}
