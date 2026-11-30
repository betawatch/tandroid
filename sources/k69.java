// default package

import android.animation.ValueAnimator;
import android.view.View;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.SecretMediaViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k69 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k69(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                o69 o69Var = (o69) obj;
                float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                o69Var.J = floatValue;
                n69 n69Var = o69Var.b;
                n69Var.setScaleY(floatValue * (o69Var.x ? 0.76f : 1.0f));
                n69Var.setScaleX(o69Var.J * (o69Var.x ? 0.76f : 1.0f));
                break;
            case 1:
                gd9 gd9Var = (gd9) obj;
                gd9Var.h = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                gd9Var.invalidateSelf();
                break;
            case 2:
                ul9 ul9Var = (ul9) obj;
                ul9Var.b0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ul9Var.requestLayout();
                ul9Var.invalidate();
                break;
            case 3:
                mm9 mm9Var = (mm9) obj;
                mm9Var.v = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mm9Var.t.run();
                break;
            case 4:
                cn9 cn9Var = (cn9) obj;
                cn9Var.c0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = cn9Var.W;
                if (view != null) {
                    view.invalidate();
                    break;
                }
                break;
            case 5:
                ui3 ui3Var = (ui3) obj;
                ui3Var.getClass();
                ui3Var.e = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ui3Var.g();
                break;
            case 6:
                ar9 ar9Var = (ar9) obj;
                float floatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ar9Var.F = floatValue2;
                yq9 yq9Var = ar9Var.a;
                yq9Var.setScaleX(1.0f - floatValue2);
                yq9Var.setScaleY(1.0f - ar9Var.F);
                ar9Var.invalidate();
                break;
            case 7:
                ((nt9) obj).k(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 8:
                ww9 ww9Var = (ww9) obj;
                float floatValue3 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ww9Var.r = floatValue3;
                ww9Var.E.setScaleX(gl.S1(0.8f, 1.0f, floatValue3));
                ww9Var.E.setScaleY(gl.S1(0.8f, 1.0f, ww9Var.r));
                ww9Var.E.setAlpha(ww9Var.r);
                ww9Var.s.invalidate();
                ww9Var.w.invalidate();
                break;
            case 9:
                hx9 hx9Var = (hx9) obj;
                hx9Var.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                hx9Var.j();
                break;
            case 10:
                ((hx9) ((le8) obj).b).invalidate();
                break;
            case 11:
                ((mx9) obj).setScrollX((int) ((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 12:
                zy9 zy9Var = (zy9) obj;
                float floatValue4 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                zy9Var.G = floatValue4;
                zy9Var.setShown(floatValue4);
                zy9Var.b(false);
                break;
            case 13:
                SecretMediaViewer secretMediaViewer = ((l0a) obj).d;
                secretMediaViewer.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer.Z.invalidate();
                break;
            case 14:
                SecretMediaViewer secretMediaViewer2 = ((l0a) obj).d;
                secretMediaViewer2.Z.k0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                secretMediaViewer2.Z.invalidate();
                break;
            case 15:
                ((SecretMediaViewer) ((le8) obj).b).Z.scrollTo(0, ((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 16:
                v0a v0aVar = (v0a) obj;
                v0aVar.w = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (v0aVar.T) {
                    v0aVar.O.invalidate();
                    break;
                }
                break;
            case 17:
                ((o2a) obj).e.V0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                break;
            case 18:
                p2a p2aVar = (p2a) obj;
                float floatValue5 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                p2aVar.r = floatValue5;
                View view2 = p2aVar.e;
                if (view2 != null) {
                    view2.setAlpha(floatValue5);
                    break;
                } else {
                    pj3 pj3Var = p2aVar.d;
                    if (pj3Var != null) {
                        pj3Var.invalidate();
                        break;
                    }
                }
                break;
            case 19:
                u3a u3aVar = (u3a) obj;
                float floatValue6 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                u3aVar.M = floatValue6;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = u3aVar.w;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setBackScaleY(floatValue6);
                drb drbVar = actionBarPopupWindow$ActionBarPopupWindowLayout.M;
                actionBarPopupWindow$ActionBarPopupWindowLayout.setAlpha(t43.g.getInterpolation(u3aVar.M));
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    float s = gl.s(u3aVar.M, i, itemsCount, 4.0f);
                    drbVar.getChildAt(i).setTranslationY((1.0f - s) * gl.M(-12.0f));
                    drbVar.getChildAt(i).setAlpha(s);
                }
                break;
            case 20:
                ((m5a) obj).setContainerHeight(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 21:
                c6a c6aVar = (c6a) obj;
                c6aVar.r = ((Float) c6aVar.x.getAnimatedValue()).floatValue();
                c6aVar.invalidate();
                break;
            case 22:
                r6a r6aVar = (r6a) obj;
                r6aVar.J = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                r6aVar.e.setTranslationY(((-r6aVar.d) + r6aVar.getMeasuredHeight()) - r6aVar.w);
                break;
            case 23:
                paa paaVar = (paa) obj;
                paaVar.n = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                paaVar.invalidate();
                break;
            case 24:
                ((gea) obj).j0(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 25:
                bga bgaVar = (bga) obj;
                xga xgaVar = bgaVar.b;
                xgaVar.p2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xgaVar.m1.invalidate();
                bgaVar.invalidate();
                break;
            case 26:
                ((hu3) obj).setOffsetY(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            case 27:
                sla slaVar = (sla) obj;
                slaVar.T0(slaVar.getTabProgress());
                break;
            case 28:
                ((nka) obj).h.invalidate();
                break;
            default:
                vla vlaVar = (vla) obj;
                vlaVar.j0 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                vlaVar.invalidate();
                break;
        }
    }
}
