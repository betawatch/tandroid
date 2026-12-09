// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f09 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ f09(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                g09 g09Var = (g09) obj;
                float V1 = bm.V1(valueAnimator.getAnimatedFraction(), g09Var.e);
                ProfileActivity profileActivity = g09Var.n;
                eua euaVar = profileActivity.U0;
                if (euaVar != null && !profileActivity.q2) {
                    float f = 1.0f - V1;
                    euaVar.setScaleX(f);
                    profileActivity.U0.setScaleY(f);
                    profileActivity.U0.setAlpha(f);
                }
                g09Var.setScaleX(V1);
                g09Var.setScaleY(V1);
                g09Var.setAlpha(V1);
                break;
            case 1:
                j19 j19Var = (j19) obj;
                j19Var.I.E = bm.U1(j19Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                break;
            case 2:
                r39 r39Var = (r39) obj;
                r39Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r39Var.c();
                break;
            case 3:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                my8 my8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                my8Var.S = floatValue;
                my8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 4:
                z59 z59Var = (z59) obj;
                z59Var.E = bm.V1(valueAnimator.getAnimatedFraction(), z59Var.F);
                z59Var.h.setTextColor(vo2.f(z59Var.E, nwb.x0(null, nwb.z6, false), nwb.x0(null, nwb.q6, false)));
                break;
            case 5:
                s79 s79Var = (s79) obj;
                s79Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                s79Var.invalidate();
                break;
            case 6:
                ((a89) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 7:
                kb9 kb9Var = (kb9) obj;
                kb9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                kb9Var.invalidate();
                break;
            case 8:
                vb9 vb9Var = (vb9) obj;
                vb9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vb9Var.e.setAlpha(floatValue2);
                vb9Var.h.setAlpha(1.0f - floatValue2);
                break;
            case 9:
                nc9 nc9Var = (nc9) obj;
                nc9Var.C0 = ((Float) nc9Var.z0.getAnimatedValue()).floatValue();
                pu puVar = nc9Var.T;
                if (puVar != null) {
                    puVar.invalidate();
                }
                nc9Var.invalidate();
                break;
            case 10:
                r73 r73Var = (r73) obj;
                r73Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r73Var.setScaleX(floatValue3);
                r73Var.setScaleY(floatValue3);
                ((nc9) r73Var.c).T.invalidate();
                break;
            case 11:
                ((vv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 12:
                lc9 lc9Var = (lc9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                lc9Var.J = floatValue4;
                kc9 kc9Var = lc9Var.b;
                kc9Var.setScaleY(floatValue4 * (lc9Var.x ? 0.76f : 1.0f));
                kc9Var.setScaleX(lc9Var.J * (lc9Var.x ? 0.76f : 1.0f));
                break;
            case 13:
                bj9 bj9Var = (bj9) obj;
                bj9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                bj9Var.invalidateSelf();
                break;
            case 14:
                gr9 gr9Var = (gr9) obj;
                gr9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gr9Var.requestLayout();
                gr9Var.invalidate();
                break;
            case 15:
                yr9 yr9Var = (yr9) obj;
                yr9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yr9Var.t.run();
                break;
            case 16:
                os9 os9Var = (os9) obj;
                os9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = os9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 17:
                tk3 tk3Var = (tk3) obj;
                tk3Var.getClass();
                tk3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                tk3Var.g();
                break;
            case 18:
                mw9 mw9Var = (mw9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mw9Var.F = floatValue5;
                lw9 lw9Var = mw9Var.a;
                lw9Var.setScaleX(1.0f - floatValue5);
                lw9Var.setScaleY(1.0f - mw9Var.F);
                mw9Var.invalidate();
                break;
            case 19:
                ((cz9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                j2a j2aVar = (j2a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j2aVar.r = floatValue6;
                j2aVar.E.setScaleX(bm.U1(0.8f, 1.0f, floatValue6));
                j2aVar.E.setScaleY(bm.U1(0.8f, 1.0f, j2aVar.r));
                j2aVar.E.setAlpha(j2aVar.r);
                j2aVar.s.invalidate();
                j2aVar.w.invalidate();
                break;
            case 21:
                u2a u2aVar = (u2a) obj;
                u2aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u2aVar.j();
                break;
            case 22:
                ((u2a) ((ik8) obj).b).invalidate();
                break;
            case 23:
                ((z2a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 24:
                m4a m4aVar = (m4a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m4aVar.G = floatValue7;
                m4aVar.setShown(floatValue7);
                m4aVar.b(false);
                break;
            case 25:
                SecretMediaViewer secretMediaViewer = ((x5a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                break;
            case 26:
                SecretMediaViewer secretMediaViewer2 = ((x5a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                break;
            case 27:
                ((SecretMediaViewer) ((ik8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 28:
                h6a h6aVar = (h6a) obj;
                h6aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (h6aVar.T) {
                    h6aVar.O.invalidate();
                    break;
                }
                break;
            default:
                ((b8a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
        }
    }
}
