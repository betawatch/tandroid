// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import java.util.HashMap;
import java.util.Iterator;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class h0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.N = null;
                actionBarOverlayLayout.w = false;
                break;
            case 14:
                xy xyVar = (xy) obj;
                AnimatorSet animatorSet = xyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xyVar.y = null;
                    xyVar.E = (byte) 0;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                i0 i0Var = (i0) obj;
                i0Var.O = null;
                i0Var.M = i0Var.N;
                i0Var.requestLayout();
                break;
            case 1:
                t1 t1Var = (t1) obj;
                ((gy8) t1Var).f0.e.c.r = false;
                FrameLayout frameLayout = t1Var.K;
                if (frameLayout.getBackground() == null) {
                    frameLayout.setBackground(t1Var.L);
                    break;
                }
                break;
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.N = null;
                actionBarOverlayLayout.w = false;
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                actionBarPopupWindow$ActionBarPopupWindowLayout.n = false;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                    if (!(childAt instanceof k8)) {
                        childAt.setTranslationY(0.0f);
                        childAt.setAlpha(childAt.isEnabled() ? 1.0f : 0.5f);
                    }
                }
                break;
            case 4:
                ((yw2) obj).run();
                break;
            case 5:
                hb hbVar = (hb) obj;
                if (!hbVar.e) {
                    hbVar.j();
                    break;
                }
                break;
            case 6:
                HashMap hashMap = pl.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 7:
                en enVar = (en) obj;
                enVar.d = null;
                enVar.b.clear();
                break;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                break;
            case 9:
                super.onAnimationEnd(animator);
                un unVar = (un) obj;
                unVar.b();
                unVar.o = null;
                unVar.j = 0.0f;
                unVar.m = 0.0f;
                unVar.l = 0.0f;
                unVar.k = 0.0f;
                unVar.r = 0.0f;
                unVar.q = 0.0f;
                unVar.invalidateSelf();
                Runnable runnable = unVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                unVar.t = null;
                CharSequence charSequence = unVar.u;
                if (charSequence != null) {
                    unVar.t(charSequence, true, unVar.v);
                    unVar.u = null;
                    unVar.v = false;
                    break;
                } else {
                    c1 c1Var = unVar.J;
                    if (c1Var != null) {
                        c1Var.run();
                        break;
                    }
                }
                break;
            case 10:
                rs rsVar = (rs) obj;
                Button button = rsVar.n;
                l29 l29Var = rsVar.f;
                if (button == l29Var) {
                    rsVar.e.setVisibility(4);
                    break;
                } else {
                    l29Var.setVisibility(4);
                    break;
                }
            case 11:
                super.onAnimationEnd(animator);
                qt qtVar = (qt) obj;
                if (qtVar != null) {
                    qtVar.run();
                    break;
                }
                break;
            case 12:
                o oVar = (o) obj;
                Runnable runnable2 = oVar.b0;
                if (runnable2 != null) {
                    runnable2.run();
                    oVar.b0 = null;
                    break;
                }
                break;
            case 13:
                fx fxVar = (fx) obj;
                fxVar.x = 1.0f;
                fxVar.A();
                fxVar.u();
                fxVar.r();
                fxVar.a.e();
                break;
            case 14:
                xy xyVar = (xy) obj;
                AnimatorSet animatorSet = xyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xyVar.y = null;
                    xyVar.E = (byte) 0;
                    pl.e3(new c1(this, (byte) 27));
                }
                rt7.e().k(rt7.m1, 512);
                break;
            case 15:
                uy uyVar = (uy) obj;
                AnimatorSet animatorSet2 = uyVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    uyVar.c = null;
                }
                rt7.e().k(rt7.m1, 512);
                break;
            case 16:
                bf0 bf0Var = (bf0) obj;
                bf0Var.setVisibility(8);
                bf0Var.setImageDrawable(null);
                bf0Var.setAlpha(1.0f);
                break;
            case 17:
                mc0 mc0Var = (mc0) ((yb0) obj).i1;
                mc0Var.f = false;
                mc0Var.e.setVisibility(8);
                break;
            case 18:
                ((qc0) obj).setVisibility(8);
                break;
            case 19:
                tc0 tc0Var = (tc0) obj;
                tc0Var.c = false;
                tc0Var.invalidate();
                break;
            case 20:
                gd0 gd0Var = (gd0) obj;
                if (gd0Var.f != null) {
                    gd0Var.e = 1.0f;
                    gd0Var.k();
                    if (gd0Var.g) {
                        gd0Var.g = false;
                        Runnable runnable3 = gd0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    gd0Var.d();
                }
                gd0Var.f = null;
                break;
            case 21:
                super.onAnimationEnd(animator);
                ng0 ng0Var = (ng0) obj;
                if (!ng0Var.j1) {
                    ng0Var.v0 = false;
                    ng0Var.u0.setVisibility(8);
                    ng0Var.invalidate();
                }
                ng0Var.g0 = false;
                break;
            case 22:
                kn0 kn0Var = (kn0) obj;
                kn0Var.b = 1.0f;
                kn0Var.invalidate();
                break;
            case 23:
                ((jp0) obj).i0.setVisibility(8);
                break;
            case 24:
                super.onAnimationEnd(animator);
                ((up0) obj).x = null;
                break;
            case 25:
                yp0 yp0Var = (yp0) obj;
                yp0Var.setVisibility(8);
                yp0Var.a = null;
                break;
            case 26:
                ((pw0) obj).s.setVisibility(8);
                break;
            case 27:
                ((vx0) obj).F.setVisibility(8);
                break;
            case 28:
                xy0 xy0Var = (xy0) obj;
                if (xy0Var.G == animator) {
                    xy0Var.H = xy0Var.I;
                    Iterator it = xy0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    break;
                }
                break;
            default:
                fz0 fz0Var = (fz0) obj;
                xy0 xy0Var2 = fz0Var.a;
                if (xy0Var2 != null) {
                    xy0Var2.b = true;
                    xy0Var2.invalidate();
                }
                fz0Var.W = fz0Var.V ? 1.0f : 0.0f;
                fz0Var.invalidate();
                if (!fz0Var.V) {
                    fz0Var.S.clear();
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((gy8) ((t1) obj)).f0.e.c.r = true;
                break;
            case 18:
                ((qc0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
