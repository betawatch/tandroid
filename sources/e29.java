// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.Stories.ProfileStoriesView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e29 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e29(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f29 f29Var = (f29) obj;
                f29Var.I.E = bm.U1(f29Var.K, 0.0f, valueAnimator.getAnimatedFraction());
                break;
            case 1:
                l49 l49Var = (l49) obj;
                l49Var.r = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l49Var.c();
                break;
            case 2:
                ProfileStoriesView profileStoriesView = (ProfileStoriesView) obj;
                int i = ProfileStoriesView.t0;
                hz8 hz8Var = profileStoriesView.h;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                profileStoriesView.H = floatValue;
                hz8Var.S = floatValue;
                hz8Var.invalidate();
                profileStoriesView.invalidate();
                break;
            case 3:
                t69 t69Var = (t69) obj;
                t69Var.E = bm.V1(valueAnimator.getAnimatedFraction(), t69Var.F);
                t69Var.h.setTextColor(hp2.f(t69Var.E, cyb.v0(null, cyb.t6, false), cyb.v0(null, cyb.k6, false)));
                break;
            case 4:
                m89 m89Var = (m89) obj;
                m89Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                m89Var.invalidate();
                break;
            case 5:
                ((v89) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 6:
                fc9 fc9Var = (fc9) obj;
                fc9Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fc9Var.invalidate();
                break;
            case 7:
                qc9 qc9Var = (qc9) obj;
                qc9Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                qc9Var.e.setAlpha(floatValue2);
                qc9Var.h.setAlpha(1.0f - floatValue2);
                break;
            case 8:
                jd9 jd9Var = (jd9) obj;
                jd9Var.C0 = ((Float) jd9Var.z0.getAnimatedValue()).floatValue();
                m7a m7aVar = jd9Var.T;
                if (m7aVar != null) {
                    m7aVar.invalidate();
                }
                jd9Var.invalidate();
                break;
            case 9:
                d83 d83Var = (d83) obj;
                d83Var.getClass();
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d83Var.setScaleX(floatValue3);
                d83Var.setScaleY(floatValue3);
                ((jd9) d83Var.c).T.invalidate();
                break;
            case 10:
                ((fw2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 11:
                hd9 hd9Var = (hd9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hd9Var.J = floatValue4;
                gd9 gd9Var = hd9Var.b;
                gd9Var.setScaleY(floatValue4 * (hd9Var.x ? 0.76f : 1.0f));
                gd9Var.setScaleX(hd9Var.J * (hd9Var.x ? 0.76f : 1.0f));
                break;
            case 12:
                xj9 xj9Var = (xj9) obj;
                xj9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xj9Var.invalidateSelf();
                break;
            case 13:
                gs9 gs9Var = (gs9) obj;
                gs9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gs9Var.requestLayout();
                gs9Var.invalidate();
                break;
            case 14:
                zs9 zs9Var = (zs9) obj;
                zs9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zs9Var.t.run();
                break;
            case 15:
                pt9 pt9Var = (pt9) obj;
                pt9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = pt9Var.Y;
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
                mx9 mx9Var = (mx9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mx9Var.F = floatValue5;
                lx9 lx9Var = mx9Var.a;
                lx9Var.setScaleX(1.0f - floatValue5);
                lx9Var.setScaleY(1.0f - mx9Var.F);
                mx9Var.invalidate();
                break;
            case 18:
                ((b0a) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 19:
                j3a j3aVar = (j3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                j3aVar.r = floatValue6;
                j3aVar.E.setScaleX(bm.U1(0.8f, 1.0f, floatValue6));
                j3aVar.E.setScaleY(bm.U1(0.8f, 1.0f, j3aVar.r));
                j3aVar.E.setAlpha(j3aVar.r);
                j3aVar.s.invalidate();
                j3aVar.w.invalidate();
                break;
            case 20:
                u3a u3aVar = (u3a) obj;
                u3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3aVar.j();
                break;
            case 21:
                ((u3a) ((cl8) obj).b).invalidate();
                break;
            case 22:
                ((z3a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 23:
                l5a l5aVar = (l5a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                l5aVar.G = floatValue7;
                l5aVar.setShown(floatValue7);
                l5aVar.b(false);
                break;
            case 24:
                SecretMediaViewer secretMediaViewer = ((w6a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                break;
            case 25:
                SecretMediaViewer secretMediaViewer2 = ((w6a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                break;
            case 26:
                ((SecretMediaViewer) ((cl8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 27:
                g7a g7aVar = (g7a) obj;
                g7aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (g7aVar.T) {
                    g7aVar.O.invalidate();
                    break;
                }
                break;
            case 28:
                ((b9a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            default:
                c9a c9aVar = (c9a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c9aVar.r = floatValue8;
                View view2 = c9aVar.e;
                if (view2 == null) {
                    am3 am3Var = c9aVar.d;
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
