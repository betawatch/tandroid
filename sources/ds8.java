// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ds8 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ds8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((es8) obj).G.a.invalidate();
                break;
            case 1:
                rt8 rt8Var = (rt8) obj;
                float[] fArr = rt8Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                rt8Var.J = animatedFraction;
                rt8Var.e(true, pm.W1(animatedFraction, fArr));
                break;
            case 2:
                st8 st8Var = (st8) obj;
                float W1 = pm.W1(valueAnimator.getAnimatedFraction(), st8Var.e);
                ProfileActivity profileActivity = st8Var.n;
                zja zjaVar = profileActivity.X0;
                if (zjaVar != null && !profileActivity.t2) {
                    float f = 1.0f - W1;
                    zjaVar.setScaleX(f);
                    profileActivity.X0.setScaleY(f);
                    profileActivity.X0.setAlpha(f);
                }
                st8Var.setScaleX(W1);
                st8Var.setScaleY(W1);
                st8Var.setAlpha(W1);
                break;
            case 3:
                ru8 ru8Var = (ru8) obj;
                ru8Var.L.E = pm.V1(ru8Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                break;
            case 4:
                ax8 ax8Var = (ax8) obj;
                ax8Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ax8Var.c();
                break;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                js8 js8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                js8Var.V = floatValue;
                js8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 6:
                ez8 ez8Var = (ez8) obj;
                ez8Var.H = pm.W1(valueAnimator.getAnimatedFraction(), ez8Var.I);
                ez8Var.h.setTextColor(im2.f(ez8Var.H, eve.v0(null, eve.t6, false), eve.v0(null, eve.k6, false)));
                break;
            case 7:
                a19 a19Var = (a19) obj;
                a19Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                a19Var.invalidate();
                break;
            case 8:
                ((h19) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                p49 p49Var = (p49) obj;
                p49Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p49Var.invalidate();
                break;
            case 10:
                w49 w49Var = (w49) obj;
                w49Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w49Var.e.setAlpha(floatValue2);
                w49Var.h.setAlpha(1.0f - floatValue2);
                break;
            case 11:
                o59 o59Var = (o59) obj;
                o59Var.F0 = ((Float) o59Var.C0.getAnimatedValue()).floatValue();
                ey9 ey9Var = o59Var.W;
                if (ey9Var != null) {
                    ey9Var.invalidate();
                }
                o59Var.invalidate();
                break;
            case 12:
                m43 m43Var = (m43) obj;
                m43Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m43Var.setScaleX(floatValue3);
                m43Var.setScaleY(floatValue3);
                ((o59) m43Var.c).W.invalidate();
                break;
            case 13:
                ((dt2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 14:
                m59 m59Var = (m59) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m59Var.M = floatValue4;
                l59 l59Var = m59Var.b;
                l59Var.setScaleY(floatValue4 * (m59Var.x ? 0.76f : 1.0f));
                l59Var.setScaleX(m59Var.M * (m59Var.x ? 0.76f : 1.0f));
                break;
            case 15:
                tb9 tb9Var = (tb9) obj;
                tb9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tb9Var.invalidateSelf();
                break;
            case 16:
                ij9 ij9Var = (ij9) obj;
                ij9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ij9Var.requestLayout();
                ij9Var.invalidate();
                break;
            case 17:
                xj9 xj9Var = (xj9) obj;
                xj9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xj9Var.t.run();
                break;
            case 18:
                nk9 nk9Var = (nk9) obj;
                nk9Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = nk9Var.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 19:
                aj3 aj3Var = (aj3) obj;
                aj3Var.getClass();
                aj3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aj3Var.g();
                break;
            case 20:
                ho9 ho9Var = (ho9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ho9Var.I = floatValue5;
                go9 go9Var = ho9Var.a;
                go9Var.setScaleX(1.0f - floatValue5);
                go9Var.setScaleY(1.0f - ho9Var.I);
                ho9Var.invalidate();
                break;
            case 21:
                ((uq9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                fu9 fu9Var = (fu9) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fu9Var.r = floatValue6;
                fu9Var.H.setScaleX(pm.V1(0.8f, 1.0f, floatValue6));
                fu9Var.H.setScaleY(pm.V1(0.8f, 1.0f, fu9Var.r));
                fu9Var.H.setAlpha(fu9Var.r);
                fu9Var.s.invalidate();
                fu9Var.w.invalidate();
                break;
            case 23:
                qu9 qu9Var = (qu9) obj;
                qu9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qu9Var.j();
                break;
            case 24:
                ((qu9) ((ye8) obj).b).invalidate();
                break;
            case 25:
                ((vu9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                dw9 dw9Var = (dw9) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dw9Var.J = floatValue7;
                dw9Var.setShown(floatValue7);
                dw9Var.b(false);
                break;
            case 27:
                SecretMediaViewer secretMediaViewer = ((nx9) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                break;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((nx9) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                break;
            default:
                ((SecretMediaViewer) ((ye8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
