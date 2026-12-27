// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d79 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((e79) obj).G.a.invalidate();
                break;
            case 1:
                c99 c99Var = (c99) obj;
                float[] fArr = c99Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                c99Var.J = animatedFraction;
                c99Var.e(true, an.W1(animatedFraction, fArr));
                break;
            case 2:
                e99 e99Var = (e99) obj;
                float W1 = an.W1(valueAnimator.getAnimatedFraction(), e99Var.e);
                ProfileActivity profileActivity = e99Var.n;
                u4b u4bVar = profileActivity.X0;
                if (u4bVar != null && !profileActivity.t2) {
                    float f = 1.0f - W1;
                    u4bVar.setScaleX(f);
                    profileActivity.X0.setScaleY(f);
                    profileActivity.X0.setAlpha(f);
                }
                e99Var.setScaleX(W1);
                e99Var.setScaleY(W1);
                e99Var.setAlpha(W1);
                break;
            case 3:
                ga9 ga9Var = (ga9) obj;
                ga9Var.L.E = an.V1(ga9Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                break;
            case 4:
                tc9 tc9Var = (tc9) obj;
                tc9Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc9Var.c();
                break;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                n79 n79Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                n79Var.V = floatValue;
                n79Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 6:
                df9 df9Var = (df9) obj;
                df9Var.H = an.W1(valueAnimator.getAnimatedFraction(), df9Var.I);
                df9Var.h.setTextColor(gr2.f(df9Var.H, ord.v0(null, ord.t6, false), ord.v0(null, ord.k6, false)));
                break;
            case 7:
                zg9 zg9Var = (zg9) obj;
                zg9Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zg9Var.invalidate();
                break;
            case 8:
                ((hh9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                tk9 tk9Var = (tk9) obj;
                tk9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tk9Var.invalidate();
                break;
            case 10:
                dl9 dl9Var = (dl9) obj;
                dl9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                dl9Var.e.setAlpha(floatValue2);
                dl9Var.h.setAlpha(1.0f - floatValue2);
                break;
            case 11:
                vl9 vl9Var = (vl9) obj;
                vl9Var.F0 = ((Float) vl9Var.C0.getAnimatedValue()).floatValue();
                pga pgaVar = vl9Var.W;
                if (pgaVar != null) {
                    pgaVar.invalidate();
                }
                vl9Var.invalidate();
                break;
            case 12:
                ba3 ba3Var = (ba3) obj;
                ba3Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ba3Var.setScaleX(floatValue3);
                ba3Var.setScaleY(floatValue3);
                ((vl9) ba3Var.c).W.invalidate();
                break;
            case 13:
                ((gy2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 14:
                tl9 tl9Var = (tl9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tl9Var.M = floatValue4;
                sl9 sl9Var = tl9Var.b;
                sl9Var.setScaleY(floatValue4 * (tl9Var.x ? 0.76f : 1.0f));
                sl9Var.setScaleX(tl9Var.M * (tl9Var.x ? 0.76f : 1.0f));
                break;
            case 15:
                js9 js9Var = (js9) obj;
                js9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                js9Var.invalidateSelf();
                break;
            case 16:
                r0a r0aVar = (r0a) obj;
                r0aVar.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r0aVar.requestLayout();
                r0aVar.invalidate();
                break;
            case 17:
                j1a j1aVar = (j1a) obj;
                j1aVar.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j1aVar.t.run();
                break;
            case 18:
                z1a z1aVar = (z1a) obj;
                z1aVar.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = z1aVar.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 19:
                ro3 ro3Var = (ro3) obj;
                ro3Var.getClass();
                ro3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ro3Var.g();
                break;
            case 20:
                d6a d6aVar = (d6a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d6aVar.I = floatValue5;
                c6a c6aVar = d6aVar.a;
                c6aVar.setScaleX(1.0f - floatValue5);
                c6aVar.setScaleY(1.0f - d6aVar.I);
                d6aVar.invalidate();
                break;
            case 21:
                ((x8a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                ica icaVar = (ica) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                icaVar.r = floatValue6;
                icaVar.H.setScaleX(an.V1(0.8f, 1.0f, floatValue6));
                icaVar.H.setScaleY(an.V1(0.8f, 1.0f, icaVar.r));
                icaVar.H.setAlpha(icaVar.r);
                icaVar.s.invalidate();
                icaVar.w.invalidate();
                break;
            case 23:
                tca tcaVar = (tca) obj;
                tcaVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tcaVar.j();
                break;
            case 24:
                ((tca) ((ft8) obj).b).invalidate();
                break;
            case 25:
                ((yca) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                mea meaVar = (mea) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                meaVar.J = floatValue7;
                meaVar.setShown(floatValue7);
                meaVar.b(false);
                break;
            case 27:
                SecretMediaViewer secretMediaViewer = ((xfa) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                break;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((xfa) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                break;
            default:
                ((SecretMediaViewer) ((ft8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
