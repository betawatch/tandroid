// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e69 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e69(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((f69) obj).G.a.invalidate();
                break;
            case 1:
                d89 d89Var = (d89) obj;
                float[] fArr = d89Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                d89Var.J = animatedFraction;
                d89Var.e(true, an.W1(animatedFraction, fArr));
                break;
            case 2:
                f89 f89Var = (f89) obj;
                float W1 = an.W1(valueAnimator.getAnimatedFraction(), f89Var.e);
                ProfileActivity profileActivity = f89Var.n;
                v3b v3bVar = profileActivity.X0;
                if (v3bVar != null && !profileActivity.t2) {
                    float f = 1.0f - W1;
                    v3bVar.setScaleX(f);
                    profileActivity.X0.setScaleY(f);
                    profileActivity.X0.setAlpha(f);
                }
                f89Var.setScaleX(W1);
                f89Var.setScaleY(W1);
                f89Var.setAlpha(W1);
                break;
            case 3:
                h99 h99Var = (h99) obj;
                h99Var.L.E = an.V1(h99Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                break;
            case 4:
                ub9 ub9Var = (ub9) obj;
                ub9Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ub9Var.c();
                break;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                o69 o69Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                o69Var.V = floatValue;
                o69Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 6:
                de9 de9Var = (de9) obj;
                de9Var.H = an.W1(valueAnimator.getAnimatedFraction(), de9Var.I);
                de9Var.h.setTextColor(fr2.f(de9Var.H, fqd.v0(null, fqd.t6, false), fqd.v0(null, fqd.k6, false)));
                break;
            case 7:
                yf9 yf9Var = (yf9) obj;
                yf9Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yf9Var.invalidate();
                break;
            case 8:
                ((ig9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                tj9 tj9Var = (tj9) obj;
                tj9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tj9Var.invalidate();
                break;
            case 10:
                ek9 ek9Var = (ek9) obj;
                ek9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ek9Var.e.setAlpha(floatValue2);
                ek9Var.h.setAlpha(1.0f - floatValue2);
                break;
            case 11:
                wk9 wk9Var = (wk9) obj;
                wk9Var.F0 = ((Float) wk9Var.C0.getAnimatedValue()).floatValue();
                qfa qfaVar = wk9Var.W;
                if (qfaVar != null) {
                    qfaVar.invalidate();
                }
                wk9Var.invalidate();
                break;
            case 12:
                aa3 aa3Var = (aa3) obj;
                aa3Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aa3Var.setScaleX(floatValue3);
                aa3Var.setScaleY(floatValue3);
                ((wk9) aa3Var.c).W.invalidate();
                break;
            case 13:
                ((fy2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 14:
                uk9 uk9Var = (uk9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uk9Var.M = floatValue4;
                tk9 tk9Var = uk9Var.b;
                tk9Var.setScaleY(floatValue4 * (uk9Var.x ? 0.76f : 1.0f));
                tk9Var.setScaleX(uk9Var.M * (uk9Var.x ? 0.76f : 1.0f));
                break;
            case 15:
                kr9 kr9Var = (kr9) obj;
                kr9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kr9Var.invalidateSelf();
                break;
            case 16:
                rz9 rz9Var = (rz9) obj;
                rz9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                rz9Var.requestLayout();
                rz9Var.invalidate();
                break;
            case 17:
                k0a k0aVar = (k0a) obj;
                k0aVar.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                k0aVar.t.run();
                break;
            case 18:
                a1a a1aVar = (a1a) obj;
                a1aVar.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = a1aVar.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 19:
                qo3 qo3Var = (qo3) obj;
                qo3Var.getClass();
                qo3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qo3Var.g();
                break;
            case 20:
                e5a e5aVar = (e5a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                e5aVar.I = floatValue5;
                d5a d5aVar = e5aVar.a;
                d5aVar.setScaleX(1.0f - floatValue5);
                d5aVar.setScaleY(1.0f - e5aVar.I);
                e5aVar.invalidate();
                break;
            case 21:
                ((y7a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                jba jbaVar = (jba) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jbaVar.r = floatValue6;
                jbaVar.H.setScaleX(an.V1(0.8f, 1.0f, floatValue6));
                jbaVar.H.setScaleY(an.V1(0.8f, 1.0f, jbaVar.r));
                jbaVar.H.setAlpha(jbaVar.r);
                jbaVar.s.invalidate();
                jbaVar.w.invalidate();
                break;
            case 23:
                uba ubaVar = (uba) obj;
                ubaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ubaVar.j();
                break;
            case 24:
                ((uba) ((fs8) obj).b).invalidate();
                break;
            case 25:
                ((zba) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                nda ndaVar = (nda) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ndaVar.J = floatValue7;
                ndaVar.setShown(floatValue7);
                ndaVar.b(false);
                break;
            case 27:
                SecretMediaViewer secretMediaViewer = ((yea) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                break;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((yea) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                break;
            default:
                ((SecretMediaViewer) ((fs8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
