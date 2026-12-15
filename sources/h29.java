// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i29 i29Var = (i29) obj;
                i29Var.I.E = bm.U1(i29Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                break;
            case 1:
                o49 o49Var = (o49) obj;
                o49Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o49Var.c();
                break;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                kz8 kz8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                kz8Var.S = floatValue;
                kz8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 3:
                w69 w69Var = (w69) obj;
                w69Var.E = bm.V1(valueAnimator.getAnimatedFraction(), w69Var.F);
                w69Var.h.setTextColor(hp2.f(w69Var.E, gyb.v0(null, gyb.t6, false), gyb.v0(null, gyb.k6, false)));
                break;
            case 4:
                p89 p89Var = (p89) obj;
                p89Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p89Var.invalidate();
                break;
            case 5:
                ((y89) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                ic9 ic9Var = (ic9) obj;
                ic9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ic9Var.invalidate();
                break;
            case 7:
                tc9 tc9Var = (tc9) obj;
                tc9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tc9Var.e.setAlpha(floatValue2);
                tc9Var.h.setAlpha(1.0f - floatValue2);
                break;
            case 8:
                md9 md9Var = (md9) obj;
                md9Var.C0 = ((Float) md9Var.z0.getAnimatedValue()).floatValue();
                p7a p7aVar = md9Var.T;
                if (p7aVar != null) {
                    p7aVar.invalidate();
                }
                md9Var.invalidate();
                break;
            case 9:
                d83 d83Var = (d83) obj;
                d83Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d83Var.setScaleX(floatValue3);
                d83Var.setScaleY(floatValue3);
                ((md9) d83Var.c).T.invalidate();
                break;
            case 10:
                ((fw2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 11:
                kd9 kd9Var = (kd9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kd9Var.J = floatValue4;
                jd9 jd9Var = kd9Var.b;
                jd9Var.setScaleY(floatValue4 * (kd9Var.x ? 0.76f : 1.0f));
                jd9Var.setScaleX(kd9Var.J * (kd9Var.x ? 0.76f : 1.0f));
                break;
            case 12:
                ak9 ak9Var = (ak9) obj;
                ak9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ak9Var.invalidateSelf();
                break;
            case 13:
                js9 js9Var = (js9) obj;
                js9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                js9Var.requestLayout();
                js9Var.invalidate();
                break;
            case 14:
                ct9 ct9Var = (ct9) obj;
                ct9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ct9Var.t.run();
                break;
            case 15:
                st9 st9Var = (st9) obj;
                st9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = st9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 16:
                gl3 gl3Var = (gl3) obj;
                gl3Var.getClass();
                gl3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gl3Var.g();
                break;
            case 17:
                px9 px9Var = (px9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                px9Var.F = floatValue5;
                ox9 ox9Var = px9Var.a;
                ox9Var.setScaleX(1.0f - floatValue5);
                ox9Var.setScaleY(1.0f - px9Var.F);
                px9Var.invalidate();
                break;
            case 18:
                ((e0a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 19:
                m3a m3aVar = (m3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m3aVar.r = floatValue6;
                m3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, floatValue6));
                m3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, m3aVar.r));
                m3aVar.E.setAlpha(m3aVar.r);
                m3aVar.s.invalidate();
                m3aVar.w.invalidate();
                break;
            case 20:
                x3a x3aVar = (x3a) obj;
                x3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x3aVar.j();
                break;
            case 21:
                ((x3a) ((fl8) obj).b).invalidate();
                break;
            case 22:
                ((c4a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 23:
                o5a o5aVar = (o5a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5aVar.G = floatValue7;
                o5aVar.setShown(floatValue7);
                o5aVar.b(false);
                break;
            case 24:
                SecretMediaViewer secretMediaViewer = ((z6a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                break;
            case 25:
                SecretMediaViewer secretMediaViewer2 = ((z6a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                break;
            case 26:
                ((SecretMediaViewer) ((fl8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 27:
                j7a j7aVar = (j7a) obj;
                j7aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (j7aVar.T) {
                    j7aVar.O.invalidate();
                    break;
                }
                break;
            case 28:
                ((e9a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                f9a f9aVar = (f9a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                f9aVar.r = floatValue8;
                View view2 = f9aVar.e;
                if (view2 == null) {
                    am3 am3Var = f9aVar.d;
                    if (am3Var != null) {
                        am3Var.invalidate();
                        break;
                    }
                } else {
                    view2.setAlpha(floatValue8);
                    break;
                }
                break;
        }
    }
}
