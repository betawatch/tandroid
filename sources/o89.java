// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o89 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ o89(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                x89 x89Var = (x89) obj;
                x89Var.getClass();
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                x89Var.e.setAlpha(floatValue);
                x89Var.h.setAlpha(1.0f - floatValue);
                break;
            case 1:
                q99 q99Var = (q99) obj;
                q99Var.C0 = ((Float) q99Var.z0.getAnimatedValue()).floatValue();
                eu euVar = q99Var.T;
                if (euVar != null) {
                    euVar.invalidate();
                }
                q99Var.invalidate();
                break;
            case 2:
                h73 h73Var = (h73) obj;
                h73Var.getClass();
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                h73Var.setScaleX(floatValue2);
                h73Var.setScaleY(floatValue2);
                ((q99) h73Var.c).T.invalidate();
                break;
            case 3:
                ((lv2) obj).accept((Float) valueAnimator.getAnimatedValue());
                break;
            case 4:
                o99 o99Var = (o99) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o99Var.J = floatValue3;
                n99 n99Var = o99Var.b;
                n99Var.setScaleY(floatValue3 * (o99Var.x ? 0.76f : 1.0f));
                n99Var.setScaleX(o99Var.J * (o99Var.x ? 0.76f : 1.0f));
                break;
            case 5:
                hg9 hg9Var = (hg9) obj;
                hg9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hg9Var.invalidateSelf();
                break;
            case 6:
                uo9 uo9Var = (uo9) obj;
                uo9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                uo9Var.requestLayout();
                uo9Var.invalidate();
                break;
            case 7:
                np9 np9Var = (np9) obj;
                np9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                np9Var.t.run();
                break;
            case 8:
                dq9 dq9Var = (dq9) obj;
                dq9Var.e0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = dq9Var.Y;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 9:
                jk3 jk3Var = (jk3) obj;
                jk3Var.getClass();
                jk3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                jk3Var.g();
                break;
            case 10:
                zt9 zt9Var = (zt9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zt9Var.F = floatValue4;
                yt9 yt9Var = zt9Var.a;
                yt9Var.setScaleX(1.0f - floatValue4);
                yt9Var.setScaleY(1.0f - zt9Var.F);
                zt9Var.invalidate();
                break;
            case 11:
                ((mw9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                vz9 vz9Var = (vz9) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vz9Var.r = floatValue5;
                vz9Var.E.setScaleX(ol.S1(0.8f, 1.0f, floatValue5));
                vz9Var.E.setScaleY(ol.S1(0.8f, 1.0f, vz9Var.r));
                vz9Var.E.setAlpha(vz9Var.r);
                vz9Var.s.invalidate();
                vz9Var.w.invalidate();
                break;
            case 13:
                g0a g0aVar = (g0a) obj;
                g0aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g0aVar.j();
                break;
            case 14:
                ((g0a) ((nh8) obj).b).invalidate();
                break;
            case 15:
                ((l0a) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 16:
                z1a z1aVar = (z1a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                z1aVar.G = floatValue6;
                z1aVar.setShown(floatValue6);
                z1aVar.b(false);
                break;
            case 17:
                SecretMediaViewer secretMediaViewer = ((k3a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                break;
            case 18:
                SecretMediaViewer secretMediaViewer2 = ((k3a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                break;
            case 19:
                ((SecretMediaViewer) ((nh8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 20:
                u3a u3aVar = (u3a) obj;
                u3aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (u3aVar.T) {
                    u3aVar.O.invalidate();
                    break;
                }
                break;
            case 21:
                ((n5a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 22:
                o5a o5aVar = (o5a) obj;
                float floatValue7 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o5aVar.r = floatValue7;
                View view2 = o5aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue7);
                    break;
                } else {
                    dl3 dl3Var = o5aVar.d;
                    if (dl3Var != null) {
                        dl3Var.invalidate();
                        break;
                    }
                }
                break;
            case 23:
                t6a t6aVar = (t6a) obj;
                float floatValue8 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                t6aVar.M = floatValue8;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = t6aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue8);
                kub kubVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(j63.g.getInterpolation(t6aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = ol.s(t6aVar.M, i, itemsCount, 4.0f);
                    kubVar.getChildAt(i).setTranslationY((1.0f - s) * ol.M(-12.0f));
                    kubVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 24:
                ((l8a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 25:
                b9a b9aVar = (b9a) obj;
                b9aVar.r = ((Float) b9aVar.x.getAnimatedValue()).floatValue();
                b9aVar.invalidate();
                break;
            case 26:
                q9a q9aVar = (q9a) obj;
                q9aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                q9aVar.e.setTranslationY(((-q9aVar.d) + q9aVar.getMeasuredHeight()) - q9aVar.w);
                break;
            case 27:
                oda odaVar = (oda) obj;
                odaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                odaVar.invalidate();
                break;
            case 28:
                ((fha) obj).l0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                bja bjaVar = (bja) obj;
                yja yjaVar = bjaVar.b;
                yjaVar.l2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                yjaVar.i1.invalidate();
                bjaVar.invalidate();
                break;
        }
    }
}
