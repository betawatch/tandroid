// default package

import android.animation.ValueAnimator;
import android.graphics.RectF;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.Premium.LimitPreviewView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gc4 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gc4(wz5 wz5Var, RectF rectF) {
        this.a = (byte) 27;
        this.b = wz5Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        int i = 0;
        Object obj = this.b;
        switch (b) {
            case 0:
                qc4 qc4Var = (qc4) obj;
                qc4Var.l0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qc4Var.requestLayout();
                qc4Var.invalidate();
                break;
            case 1:
                ic4 ic4Var = (ic4) obj;
                ic4Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic4Var.invalidate();
                break;
            case 2:
                fd4 fd4Var = (fd4) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                while (i < fd4Var.getChildCount()) {
                    fd4Var.getChildAt(i).setAlpha(floatValue);
                    i++;
                }
                break;
            case 3:
                fd4 fd4Var2 = (fd4) ((yc4) obj).d;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fd4Var2.I = floatValue2;
                float min = Math.min(1.0f, floatValue2 * 1.4f);
                while (i < fd4Var2.getChildCount()) {
                    fd4Var2.getChildAt(i).setAlpha(min);
                    fd4Var2.getChildAt(i).setTranslationY((1.0f - fd4Var2.I) * bm.M(6.0f));
                    i++;
                }
                fd4Var2.requestLayout();
                break;
            case 4:
                ad4 ad4Var = (ad4) obj;
                ad4Var.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ad4Var.b();
                ad4Var.invalidate();
                break;
            case 5:
                ti4 ti4Var = (ti4) obj;
                ti4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ti4Var.invalidate();
                break;
            case 6:
                ((rj4) obj).f(valueAnimator);
                break;
            case 7:
                rj4 rj4Var = ((jj4) obj).F;
                rj4Var.G.invalidate();
                rj4Var.invalidate();
                break;
            case 8:
                qk4 qk4Var = (qk4) obj;
                qk4Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ImageView imageView = qk4Var.c;
                imageView.setAlpha(floatValue3);
                float f = (floatValue3 * 0.5f) + 0.5f;
                imageView.setScaleX(f);
                imageView.setScaleY(f);
                View view = qk4Var.f;
                float f2 = 1.0f - floatValue3;
                view.setAlpha(f2);
                float f3 = (f2 * 0.5f) + 0.5f;
                view.setScaleX(f3);
                view.setScaleY(f3);
                break;
            case 9:
                zn4 zn4Var = (zn4) obj;
                zn4Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zn4Var.i();
                break;
            case 10:
                ao4 ao4Var = (ao4) obj;
                ao4Var.H = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ao4Var.invalidate();
                break;
            case 11:
                ((gp4) obj).o.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                ((ux4) obj).h1.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 13:
                yz4 yz4Var = (yz4) obj;
                yz4Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yz4Var.invalidate();
                break;
            case 14:
                n05 n05Var = (n05) obj;
                n05Var.c = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                n05Var.invalidateSelf();
                break;
            case 15:
                b15 b15Var = (b15) obj;
                b15Var.s = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                b15Var.invalidate();
                ok4 ok4Var = b15Var.x;
                if (ok4Var != null) {
                    ok4Var.run();
                    break;
                }
                break;
            case 16:
                xe5 xe5Var = (xe5) obj;
                xe5Var.K2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xe5Var.E1(true);
                xe5Var.k1.invalidate();
                xe5Var.F1.invalidate();
                break;
            case 17:
                ke5 ke5Var = (ke5) obj;
                ke5Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ke5Var.a.invalidate();
                break;
            case 18:
                ne5 ne5Var = (ne5) obj;
                ne5Var.F = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xe5 xe5Var2 = ne5Var.L;
                xe5Var2.F1.invalidate();
                xe5Var2.P3.invalidate();
                xe5Var2.b.invalidate();
                xe5Var2.A1();
                break;
            case 19:
                fg5 fg5Var = (fg5) obj;
                dg5 dg5Var = fg5Var.a;
                if (!fg5Var.H) {
                    float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    fg5Var.d0 = floatValue4;
                    fg5Var.W.setPinnedProgress(floatValue4);
                    dg5Var.setScaleX(1.0f - (fg5Var.d0 * 0.6f));
                    dg5Var.setScaleY(1.0f - (fg5Var.d0 * 0.6f));
                    if (fg5Var.Y) {
                        fg5Var.j();
                        break;
                    }
                }
                break;
            case 20:
                mg5 mg5Var = (mg5) obj;
                mg5Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg5Var.d();
                break;
            case 21:
                ni5 ni5Var = (ni5) obj;
                lf0 lf0Var = ni5Var.a;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = ni5Var.I ? 1.0f - (0.18f * floatValue5) : 0.82f + (0.18f * floatValue5);
                lf0Var.setScaleX(f4);
                lf0Var.setScaleY(f4);
                if (!ni5Var.I) {
                    floatValue5 = 1.0f - floatValue5;
                }
                ni5Var.J = floatValue5;
                ni5Var.invalidate();
                break;
            case 22:
                yl5 yl5Var = (yl5) obj;
                yl5Var.A0 = Math.max(1.0f, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                yl5Var.invalidate();
                break;
            case 23:
                nt5 nt5Var = (nt5) obj;
                nt5Var.getClass();
                nt5Var.i = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 24:
                az5 az5Var = (az5) obj;
                az5Var.X1 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                az5Var.b.invalidate();
                break;
            case 25:
                az5 az5Var2 = ((zy5) obj).e;
                az5Var2.a2 = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                az5Var2.b.invalidate();
                break;
            case 26:
                ((sz5) obj).setProgress(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 27:
                wz5 wz5Var = (wz5) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sz5 sz5Var = wz5Var.E;
                if (sz5Var != null) {
                    sz5Var.setProgress(floatValue6);
                }
                wz5Var.y(floatValue6);
                break;
            case 28:
                d26 d26Var = (d26) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d26Var.s = floatValue7;
                d26Var.d(floatValue7);
                break;
            default:
                LimitPreviewView limitPreviewView = (LimitPreviewView) obj;
                int i2 = LimitPreviewView.p0;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                limitPreviewView.c0 = floatValue8 < 0.5f ? (floatValue8 / 0.5f) * (-7.0f) : (1.0f - ((floatValue8 - 0.5f) / 0.5f)) * (-7.0f);
                break;
        }
    }

    public /* synthetic */ gc4(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
