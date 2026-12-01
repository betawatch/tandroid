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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
                jy jyVar = (jy) obj;
                AnimatorSet animatorSet = jyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jyVar.y = null;
                    jyVar.E = (byte) 0;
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
                ((iw8) t1Var).f0.e.c.r = false;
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
                ((fw2) obj).run();
                break;
            case 5:
                gb gbVar = (gb) obj;
                if (!gbVar.e) {
                    gbVar.j();
                    break;
                }
                break;
            case 6:
                HashMap hashMap = gl.l0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 7:
                qm qmVar = (qm) obj;
                qmVar.d = null;
                qmVar.b.clear();
                break;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                break;
            case 9:
                super.onAnimationEnd(animator);
                gn gnVar = (gn) obj;
                gnVar.b();
                gnVar.o = null;
                gnVar.j = 0.0f;
                gnVar.m = 0.0f;
                gnVar.l = 0.0f;
                gnVar.k = 0.0f;
                gnVar.r = 0.0f;
                gnVar.q = 0.0f;
                gnVar.invalidateSelf();
                Runnable runnable = gnVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                gnVar.t = null;
                CharSequence charSequence = gnVar.u;
                if (charSequence != null) {
                    gnVar.t(charSequence, true, gnVar.v);
                    gnVar.u = null;
                    gnVar.v = false;
                    break;
                } else {
                    c1 c1Var = gnVar.J;
                    if (c1Var != null) {
                        c1Var.run();
                        break;
                    }
                }
                break;
            case 10:
                ds dsVar = (ds) obj;
                Button button = dsVar.n;
                m09 m09Var = dsVar.f;
                if (button == m09Var) {
                    dsVar.e.setVisibility(4);
                    break;
                } else {
                    m09Var.setVisibility(4);
                    break;
                }
            case 11:
                super.onAnimationEnd(animator);
                bt btVar = (bt) obj;
                if (btVar != null) {
                    btVar.run();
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
                rw rwVar = (rw) obj;
                rwVar.x = 1.0f;
                rwVar.A();
                rwVar.u();
                rwVar.r();
                rwVar.a.e();
                break;
            case 14:
                jy jyVar = (jy) obj;
                AnimatorSet animatorSet = jyVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jyVar.y = null;
                    jyVar.E = (byte) 0;
                    gl.d3(new c1(this, (byte) 27));
                }
                nr7.e().k(100, 512);
                break;
            case 15:
                gy gyVar = (gy) obj;
                AnimatorSet animatorSet2 = gyVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    gyVar.c = null;
                }
                nr7.e().k(100, 512);
                break;
            case 16:
                ne0 ne0Var = (ne0) obj;
                ne0Var.setVisibility(8);
                ne0Var.setImageDrawable(null);
                ne0Var.setAlpha(1.0f);
                break;
            case 17:
                yb0 yb0Var = (yb0) ((kb0) obj).i1;
                yb0Var.f = false;
                yb0Var.e.setVisibility(8);
                break;
            case 18:
                ((cc0) obj).setVisibility(8);
                break;
            case 19:
                fc0 fc0Var = (fc0) obj;
                fc0Var.c = false;
                fc0Var.invalidate();
                break;
            case 20:
                sc0 sc0Var = (sc0) obj;
                if (sc0Var.f != null) {
                    sc0Var.e = 1.0f;
                    sc0Var.k();
                    if (sc0Var.g) {
                        sc0Var.g = false;
                        Runnable runnable3 = sc0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    sc0Var.d();
                }
                sc0Var.f = null;
                break;
            case 21:
                super.onAnimationEnd(animator);
                zf0 zf0Var = (zf0) obj;
                if (!zf0Var.j1) {
                    zf0Var.v0 = false;
                    zf0Var.u0.setVisibility(8);
                    zf0Var.invalidate();
                }
                zf0Var.g0 = false;
                break;
            case 22:
                xm0 xm0Var = (xm0) obj;
                xm0Var.b = 1.0f;
                xm0Var.invalidate();
                break;
            case 23:
                ((wo0) obj).i0.setVisibility(8);
                break;
            case 24:
                super.onAnimationEnd(animator);
                ((hp0) obj).x = null;
                break;
            case 25:
                lp0 lp0Var = (lp0) obj;
                lp0Var.setVisibility(8);
                lp0Var.a = null;
                break;
            case 26:
                ((cw0) obj).s.setVisibility(8);
                break;
            case 27:
                ((ix0) obj).F.setVisibility(8);
                break;
            case 28:
                ky0 ky0Var = (ky0) obj;
                if (ky0Var.G == animator) {
                    ky0Var.H = ky0Var.I;
                    Iterator it = ky0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    break;
                }
                break;
            default:
                sy0 sy0Var = (sy0) obj;
                ky0 ky0Var2 = sy0Var.a;
                if (ky0Var2 != null) {
                    ky0Var2.b = true;
                    ky0Var2.invalidate();
                }
                sy0Var.W = sy0Var.V ? 1.0f : 0.0f;
                sy0Var.invalidate();
                if (!sy0Var.V) {
                    sy0Var.S.clear();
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
                ((iw8) ((t1) obj)).f0.e.c.r = true;
                break;
            case 18:
                ((cc0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
