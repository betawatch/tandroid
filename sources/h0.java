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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                iz izVar = (iz) obj;
                AnimatorSet animatorSet = izVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    izVar.y = null;
                    izVar.E = (byte) 0;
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
                ((xz8) t1Var).l0.f.c.r = false;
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
                    if (!(childAt instanceof l8)) {
                        childAt.setTranslationY(0.0f);
                        childAt.setAlpha(childAt.isEnabled() ? 1.0f : 0.5f);
                    }
                }
                break;
            case 4:
                ((ix2) obj).run();
                break;
            case 5:
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    kbVar.j();
                    break;
                }
                break;
            case 6:
                HashMap hashMap = bm.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 7:
                qn qnVar = (qn) obj;
                qnVar.d = null;
                qnVar.b.clear();
                break;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.T1 = null;
                animatedPhoneNumberEditText.R1.clear();
                break;
            case 9:
                super.onAnimationEnd(animator);
                ho hoVar = (ho) obj;
                hoVar.b();
                hoVar.o = null;
                hoVar.j = 0.0f;
                hoVar.m = 0.0f;
                hoVar.l = 0.0f;
                hoVar.k = 0.0f;
                hoVar.r = 0.0f;
                hoVar.q = 0.0f;
                hoVar.invalidateSelf();
                Runnable runnable = hoVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                hoVar.t = null;
                CharSequence charSequence = hoVar.u;
                if (charSequence != null) {
                    hoVar.t(charSequence, true, hoVar.v);
                    hoVar.u = null;
                    hoVar.v = false;
                    break;
                } else {
                    c1 c1Var = hoVar.J;
                    if (c1Var != null) {
                        c1Var.run();
                        break;
                    }
                }
                break;
            case 10:
                ct ctVar = (ct) obj;
                Button button = ctVar.n;
                f49 f49Var = ctVar.f;
                if (button == f49Var) {
                    ctVar.e.setVisibility(4);
                    break;
                } else {
                    f49Var.setVisibility(4);
                    break;
                }
            case 11:
                super.onAnimationEnd(animator);
                bu buVar = (bu) obj;
                if (buVar != null) {
                    buVar.run();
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
                px pxVar = (px) obj;
                pxVar.x = 1.0f;
                pxVar.A();
                pxVar.t();
                pxVar.r();
                pxVar.a.e();
                break;
            case 14:
                iz izVar = (iz) obj;
                AnimatorSet animatorSet = izVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    izVar.y = null;
                    izVar.E = (byte) 0;
                    bm.f3(new c1(this, (byte) 29));
                }
                dv7.e().k(dv7.m1, 512);
                break;
            case 15:
                fz fzVar = (fz) obj;
                AnimatorSet animatorSet2 = fzVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    fzVar.c = null;
                }
                dv7.e().k(dv7.m1, 512);
                break;
            case 16:
                lf0 lf0Var = (lf0) obj;
                lf0Var.setVisibility(8);
                lf0Var.setImageDrawable(null);
                lf0Var.setAlpha(1.0f);
                break;
            case 17:
                wc0 wc0Var = (wc0) ((ic0) obj).i1;
                wc0Var.f = false;
                wc0Var.e.setVisibility(8);
                break;
            case 18:
                ((ad0) obj).setVisibility(8);
                break;
            case 19:
                dd0 dd0Var = (dd0) obj;
                dd0Var.c = false;
                dd0Var.invalidate();
                break;
            case 20:
                qd0 qd0Var = (qd0) obj;
                if (qd0Var.f != null) {
                    qd0Var.e = 1.0f;
                    qd0Var.k();
                    if (qd0Var.g) {
                        qd0Var.g = false;
                        Runnable runnable3 = qd0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    qd0Var.d();
                }
                qd0Var.f = null;
                break;
            case 21:
                super.onAnimationEnd(animator);
                xg0 xg0Var = (xg0) obj;
                if (!xg0Var.j1) {
                    xg0Var.v0 = false;
                    xg0Var.u0.setVisibility(8);
                    xg0Var.invalidate();
                }
                xg0Var.g0 = false;
                break;
            case 22:
                un0 un0Var = (un0) obj;
                un0Var.b = 1.0f;
                un0Var.invalidate();
                break;
            case 23:
                ((tp0) obj).i0.setVisibility(8);
                break;
            case 24:
                super.onAnimationEnd(animator);
                ((eq0) obj).x = null;
                break;
            case 25:
                iq0 iq0Var = (iq0) obj;
                iq0Var.setVisibility(8);
                iq0Var.a = null;
                break;
            case 26:
                ((zw0) obj).s.setVisibility(8);
                break;
            case 27:
                ((fy0) obj).F.setVisibility(8);
                break;
            case 28:
                hz0 hz0Var = (hz0) obj;
                if (hz0Var.G == animator) {
                    hz0Var.H = hz0Var.I;
                    Iterator it = hz0Var.J.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    break;
                }
                break;
            default:
                pz0 pz0Var = (pz0) obj;
                hz0 hz0Var2 = pz0Var.a;
                if (hz0Var2 != null) {
                    hz0Var2.b = true;
                    hz0Var2.invalidate();
                }
                pz0Var.W = pz0Var.V ? 1.0f : 0.0f;
                pz0Var.invalidate();
                if (!pz0Var.V) {
                    pz0Var.S.clear();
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
                ((xz8) ((t1) obj)).l0.f.c.r = true;
                break;
            case 18:
                ((ad0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
