// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class h09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((i09) obj).G.a.invalidate();
                break;
            case 1:
                a29 a29Var = (a29) obj;
                float[] fArr = a29Var.n;
                float animatedFraction = valueAnimator.getAnimatedFraction();
                a29Var.J = animatedFraction;
                a29Var.e(true, nm.W1(animatedFraction, fArr));
                break;
            case 2:
                b29 b29Var = (b29) obj;
                float W1 = nm.W1(valueAnimator.getAnimatedFraction(), b29Var.e);
                ProfileActivity profileActivity = b29Var.n;
                nva nvaVar = profileActivity.X0;
                if (nvaVar != null && !profileActivity.t2) {
                    float f = 1.0f - W1;
                    nvaVar.setScaleX(f);
                    profileActivity.X0.setScaleY(f);
                    profileActivity.X0.setAlpha(f);
                }
                b29Var.setScaleX(W1);
                b29Var.setScaleY(W1);
                b29Var.setAlpha(W1);
                break;
            case 3:
                d39 d39Var = (d39) obj;
                d39Var.L.E = nm.V1(d39Var.N, 0.0f, valueAnimator.getAnimatedFraction());
                break;
            case 4:
                p59 p59Var = (p59) obj;
                p59Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p59Var.c();
                break;
            case 5:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.w0;
                p09 p09Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.K = floatValue;
                p09Var.V = floatValue;
                p09Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 6:
                w79 w79Var = (w79) obj;
                w79Var.H = nm.W1(valueAnimator.getAnimatedFraction(), w79Var.I);
                w79Var.h.setTextColor(so2.f(w79Var.H, yle.v0(null, yle.t6, false), yle.v0(null, yle.k6, false)));
                break;
            case 7:
                t99 t99Var = (t99) obj;
                t99Var.W = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t99Var.invalidate();
                break;
            case 8:
                ((ba9) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 9:
                ld9 ld9Var = (ld9) obj;
                ld9Var.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ld9Var.invalidate();
                break;
            case 10:
                vd9 vd9Var = (vd9) obj;
                vd9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vd9Var.e.setAlpha(floatValue2);
                vd9Var.h.setAlpha(1.0f - floatValue2);
                break;
            case 11:
                ne9 ne9Var = (ne9) obj;
                ne9Var.F0 = ((Float) ne9Var.C0.getAnimatedValue()).floatValue();
                p8a p8aVar = ne9Var.W;
                if (p8aVar != null) {
                    p8aVar.invalidate();
                }
                ne9Var.invalidate();
                break;
            case 12:
                g73 g73Var = (g73) obj;
                g73Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g73Var.setScaleX(floatValue3);
                g73Var.setScaleY(floatValue3);
                ((ne9) g73Var.c).W.invalidate();
                break;
            case 13:
                ((pv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 14:
                le9 le9Var = (le9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                le9Var.M = floatValue4;
                ke9 ke9Var = le9Var.b;
                ke9Var.setScaleY(floatValue4 * (le9Var.x ? 0.76f : 1.0f));
                ke9Var.setScaleX(le9Var.M * (le9Var.x ? 0.76f : 1.0f));
                break;
            case 15:
                xk9 xk9Var = (xk9) obj;
                xk9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xk9Var.invalidateSelf();
                break;
            case 16:
                ct9 ct9Var = (ct9) obj;
                ct9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ct9Var.requestLayout();
                ct9Var.invalidate();
                break;
            case 17:
                ut9 ut9Var = (ut9) obj;
                ut9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ut9Var.t.run();
                break;
            case 18:
                ku9 ku9Var = (ku9) obj;
                ku9Var.h0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = ku9Var.b0;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 19:
                ul3 ul3Var = (ul3) obj;
                ul3Var.getClass();
                ul3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul3Var.g();
                break;
            case 20:
                py9 py9Var = (py9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                py9Var.I = floatValue5;
                oy9 oy9Var = py9Var.a;
                oy9Var.setScaleX(1.0f - floatValue5);
                oy9Var.setScaleY(1.0f - py9Var.I);
                py9Var.invalidate();
                break;
            case 21:
                ((c1a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 22:
                l4a l4aVar = (l4a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l4aVar.r = floatValue6;
                l4aVar.H.setScaleX(nm.V1(0.8f, 1.0f, floatValue6));
                l4aVar.H.setScaleY(nm.V1(0.8f, 1.0f, l4aVar.r));
                l4aVar.H.setAlpha(l4aVar.r);
                l4aVar.s.invalidate();
                l4aVar.w.invalidate();
                break;
            case 23:
                w4a w4aVar = (w4a) obj;
                w4aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w4aVar.j();
                break;
            case 24:
                ((w4a) ((nm8) obj).b).invalidate();
                break;
            case 25:
                ((b5a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 26:
                m6a m6aVar = (m6a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m6aVar.J = floatValue7;
                m6aVar.setShown(floatValue7);
                m6aVar.b(false);
                break;
            case 27:
                SecretMediaViewer secretMediaViewer = ((x7a) obj).d;
                secretMediaViewer.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.c0.invalidate();
                break;
            case 28:
                SecretMediaViewer secretMediaViewer2 = ((x7a) obj).d;
                secretMediaViewer2.c0.n0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.c0.invalidate();
                break;
            default:
                ((SecretMediaViewer) ((nm8) obj).b).c0.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
        }
    }
}
