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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                wy wyVar = (wy) obj;
                AnimatorSet animatorSet = wyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wyVar.y = null;
                    wyVar.E = (byte) 0;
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
                ((ax8) t1Var).f0.e.c.r = false;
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
                    if (!(childAt instanceof j8)) {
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
                HashMap hashMap = ol.l0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 7:
                dn dnVar = (dn) obj;
                dnVar.d = null;
                dnVar.b.clear();
                break;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                break;
            case 9:
                super.onAnimationEnd(animator);
                tn tnVar = (tn) obj;
                tnVar.b();
                tnVar.o = null;
                tnVar.j = 0.0f;
                tnVar.m = 0.0f;
                tnVar.l = 0.0f;
                tnVar.k = 0.0f;
                tnVar.r = 0.0f;
                tnVar.q = 0.0f;
                tnVar.invalidateSelf();
                Runnable runnable = tnVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                tnVar.t = null;
                CharSequence charSequence = tnVar.u;
                if (charSequence != null) {
                    tnVar.t(charSequence, true, tnVar.v);
                    tnVar.u = null;
                    tnVar.v = false;
                    break;
                } else {
                    c1 c1Var = tnVar.J;
                    if (c1Var != null) {
                        c1Var.run();
                        break;
                    }
                }
                break;
            case 10:
                qs qsVar = (qs) obj;
                Button button = qsVar.n;
                e19 e19Var = qsVar.f;
                if (button == e19Var) {
                    qsVar.e.setVisibility(4);
                    break;
                } else {
                    e19Var.setVisibility(4);
                    break;
                }
            case 11:
                super.onAnimationEnd(animator);
                pt ptVar = (pt) obj;
                if (ptVar != null) {
                    ptVar.run();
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
                ex exVar = (ex) obj;
                exVar.x = 1.0f;
                exVar.A();
                exVar.u();
                exVar.r();
                exVar.a.e();
                break;
            case 14:
                wy wyVar = (wy) obj;
                AnimatorSet animatorSet = wyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wyVar.y = null;
                    wyVar.E = (byte) 0;
                    ol.d3(new c1(this, (byte) 27));
                }
                es7.e().k(100, 512);
                break;
            case 15:
                ty tyVar = (ty) obj;
                AnimatorSet animatorSet2 = tyVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    tyVar.c = null;
                }
                es7.e().k(100, 512);
                break;
            case 16:
                af0 af0Var = (af0) obj;
                af0Var.setVisibility(8);
                af0Var.setImageDrawable(null);
                af0Var.setAlpha(1.0f);
                break;
            case 17:
                lc0 lc0Var = (lc0) ((xb0) obj).i1;
                lc0Var.f = false;
                lc0Var.e.setVisibility(8);
                break;
            case 18:
                ((pc0) obj).setVisibility(8);
                break;
            case 19:
                sc0 sc0Var = (sc0) obj;
                sc0Var.c = false;
                sc0Var.invalidate();
                break;
            case 20:
                fd0 fd0Var = (fd0) obj;
                if (fd0Var.f != null) {
                    fd0Var.e = 1.0f;
                    fd0Var.k();
                    if (fd0Var.g) {
                        fd0Var.g = false;
                        Runnable runnable3 = fd0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    fd0Var.d();
                }
                fd0Var.f = null;
                break;
            case 21:
                super.onAnimationEnd(animator);
                mg0 mg0Var = (mg0) obj;
                if (!mg0Var.j1) {
                    mg0Var.v0 = false;
                    mg0Var.u0.setVisibility(8);
                    mg0Var.invalidate();
                }
                mg0Var.g0 = false;
                break;
            case 22:
                jn0 jn0Var = (jn0) obj;
                jn0Var.b = 1.0f;
                jn0Var.invalidate();
                break;
            case 23:
                ((ip0) obj).i0.setVisibility(8);
                break;
            case 24:
                super.onAnimationEnd(animator);
                ((tp0) obj).x = null;
                break;
            case 25:
                xp0 xp0Var = (xp0) obj;
                xp0Var.setVisibility(8);
                xp0Var.a = null;
                break;
            case 26:
                ((ow0) obj).s.setVisibility(8);
                break;
            case 27:
                ((ux0) obj).F.setVisibility(8);
                break;
            case 28:
                wy0 wy0Var = (wy0) obj;
                if (wy0Var.G == animator) {
                    wy0Var.H = wy0Var.I;
                    Iterator it = wy0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    break;
                }
                break;
            default:
                ez0 ez0Var = (ez0) obj;
                wy0 wy0Var2 = ez0Var.a;
                if (wy0Var2 != null) {
                    wy0Var2.b = true;
                    wy0Var2.invalidate();
                }
                ez0Var.W = ez0Var.V ? 1.0f : 0.0f;
                ez0Var.invalidate();
                if (!ez0Var.V) {
                    ez0Var.S.clear();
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
                ((ax8) ((t1) obj)).f0.e.c.r = true;
                break;
            case 18:
                ((pc0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
