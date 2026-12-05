// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e49 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e49(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                h49 h49Var = (h49) obj;
                h49Var.E = pl.U1(valueAnimator.getAnimatedFraction(), h49Var.F);
                h49Var.h.setTextColor(mo2.f(h49Var.E, lvb.w0(null, lvb.z6, false), lvb.w0(null, lvb.q6, false)));
                break;
            case 1:
                d69 d69Var = (d69) obj;
                d69Var.T = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d69Var.invalidate();
                break;
            case 2:
                ((l69) obj).d.setReveal(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 3:
                w99 w99Var = (w99) obj;
                w99Var.G = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                w99Var.invalidate();
                break;
            case 4:
                ga9 ga9Var = (ga9) obj;
                ga9Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ga9Var.e.setAlpha(floatValue);
                ga9Var.h.setAlpha(1.0f - floatValue);
                break;
            case 5:
                za9 za9Var = (za9) obj;
                za9Var.C0 = ((Float) za9Var.z0.getAnimatedValue()).floatValue();
                fu fuVar = za9Var.T;
                if (fuVar != null) {
                    fuVar.invalidate();
                }
                za9Var.invalidate();
                break;
            case 6:
                h73 h73Var = (h73) obj;
                h73Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h73Var.setScaleX(floatValue2);
                h73Var.setScaleY(floatValue2);
                ((za9) h73Var.c).T.invalidate();
                break;
            case 7:
                ((lv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 8:
                xa9 xa9Var = (xa9) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xa9Var.J = floatValue3;
                wa9 wa9Var = xa9Var.b;
                wa9Var.setScaleY(floatValue3 * (xa9Var.x ? 0.76f : 1.0f));
                wa9Var.setScaleX(xa9Var.J * (xa9Var.x ? 0.76f : 1.0f));
                break;
            case 9:
                nh9 nh9Var = (nh9) obj;
                nh9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                nh9Var.invalidateSelf();
                break;
            case 10:
                aq9 aq9Var = (aq9) obj;
                aq9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                aq9Var.requestLayout();
                aq9Var.invalidate();
                break;
            case 11:
                sq9 sq9Var = (sq9) obj;
                sq9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sq9Var.t.run();
                break;
            case 12:
                ir9 ir9Var = (ir9) obj;
                ir9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = ir9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 13:
                jk3 jk3Var = (jk3) obj;
                jk3Var.getClass();
                jk3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jk3Var.g();
                break;
            case 14:
                fv9 fv9Var = (fv9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                fv9Var.F = floatValue4;
                ev9 ev9Var = fv9Var.a;
                ev9Var.setScaleX(1.0f - floatValue4);
                ev9Var.setScaleY(1.0f - fv9Var.F);
                fv9Var.invalidate();
                break;
            case 15:
                ((vx9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                d1a d1aVar = (d1a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                d1aVar.r = floatValue5;
                d1aVar.E.setScaleX(pl.T1(0.8f, 1.0f, floatValue5));
                d1aVar.E.setScaleY(pl.T1(0.8f, 1.0f, d1aVar.r));
                d1aVar.E.setAlpha(d1aVar.r);
                d1aVar.s.invalidate();
                d1aVar.w.invalidate();
                break;
            case 17:
                o1a o1aVar = (o1a) obj;
                o1aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o1aVar.j();
                break;
            case 18:
                ((o1a) ((vi8) obj).b).invalidate();
                break;
            case 19:
                ((t1a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 20:
                g3a g3aVar = (g3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g3aVar.G = floatValue6;
                g3aVar.setShown(floatValue6);
                g3aVar.b(false);
                break;
            case 21:
                SecretMediaViewer secretMediaViewer = ((t4a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                break;
            case 22:
                SecretMediaViewer secretMediaViewer2 = ((t4a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                break;
            case 23:
                ((SecretMediaViewer) ((vi8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 24:
                d5a d5aVar = (d5a) obj;
                d5aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (d5aVar.T) {
                    d5aVar.O.invalidate();
                    break;
                }
                break;
            case 25:
                ((w6a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 26:
                x6a x6aVar = (x6a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x6aVar.r = floatValue7;
                View view2 = x6aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    break;
                } else {
                    dl3 dl3Var = x6aVar.d;
                    if (dl3Var != null) {
                        dl3Var.invalidate();
                        break;
                    }
                }
                break;
            case 27:
                c8a c8aVar = (c8a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                c8aVar.M = floatValue8;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = c8aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue8);
                zvb zvbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(c8aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = pl.s(c8aVar.M, i, itemsCount, 4.0f);
                    zvbVar.getChildAt(i).setTranslationY((1.0f - s) * pl.M(-12.0f));
                    zvbVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 28:
                ((t9a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                jaa jaaVar = (jaa) obj;
                jaaVar.r = ((Float) jaaVar.x.getAnimatedValue()).floatValue();
                jaaVar.invalidate();
                break;
        }
    }
}
