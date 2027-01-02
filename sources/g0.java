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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ g0(Object obj, byte b) {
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
                actionBarOverlayLayout.Q = null;
                actionBarOverlayLayout.w = false;
                break;
            case 15:
                sz szVar = (sz) obj;
                AnimatorSet animatorSet = szVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    szVar.y = null;
                    szVar.H = (byte) 0;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                h0 h0Var = (h0) obj;
                h0Var.R = null;
                h0Var.P = h0Var.Q;
                h0Var.requestLayout();
                break;
            case 1:
                s1 s1Var = (s1) obj;
                ((kt8) s1Var).i0.e.c.r = false;
                FrameLayout frameLayout = s1Var.N;
                if (frameLayout.getBackground() == null) {
                    frameLayout.setBackground(s1Var.O);
                    break;
                }
                break;
            case 2:
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) obj;
                actionBarOverlayLayout.Q = null;
                actionBarOverlayLayout.w = false;
                break;
            case 3:
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj;
                actionBarPopupWindow$ActionBarPopupWindowLayout.n = false;
                int itemsCount = actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount();
                for (int i = 0; i < itemsCount; i++) {
                    View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.P.getChildAt(i);
                    if (!(childAt instanceof l8)) {
                        childAt.setTranslationY(0.0f);
                        childAt.setAlpha(childAt.isEnabled() ? 1.0f : 0.5f);
                    }
                }
                break;
            case 4:
                ((mu2) obj).run();
                break;
            case 5:
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    kbVar.j();
                    break;
                }
                break;
            case 6:
                kc kcVar = (kc) obj;
                if (kcVar.d == animator) {
                    kcVar.d = null;
                    kcVar.a();
                    break;
                }
                break;
            case 7:
                ((uc) obj).h = 0.0f;
                break;
            case 8:
                HashMap hashMap = pm.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 9:
                fo foVar = (fo) obj;
                foVar.d = null;
                foVar.b.clear();
                break;
            case 10:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.W1 = null;
                animatedPhoneNumberEditText.U1.clear();
                break;
            case 11:
                super.onAnimationEnd(animator);
                wo woVar = (wo) obj;
                woVar.b();
                woVar.o = null;
                woVar.j = 0.0f;
                woVar.m = 0.0f;
                woVar.l = 0.0f;
                woVar.k = 0.0f;
                woVar.r = 0.0f;
                woVar.q = 0.0f;
                woVar.invalidateSelf();
                Runnable runnable = woVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                woVar.t = null;
                CharSequence charSequence = woVar.u;
                if (charSequence != null) {
                    woVar.t(charSequence, true, woVar.v);
                    woVar.u = null;
                    woVar.v = false;
                    break;
                } else {
                    oo ooVar = woVar.J;
                    if (ooVar != null) {
                        ooVar.run();
                        break;
                    }
                }
                break;
            case 12:
                rt rtVar = (rt) obj;
                Button button = rtVar.n;
                nx8 nx8Var = rtVar.f;
                if (button == nx8Var) {
                    rtVar.e.setVisibility(4);
                    break;
                } else {
                    nx8Var.setVisibility(4);
                    break;
                }
            case 13:
                super.onAnimationEnd(animator);
                pu puVar = (pu) obj;
                if (puVar != null) {
                    puVar.run();
                    break;
                }
                break;
            case 14:
                wx wxVar = (wx) obj;
                wxVar.x = 1.0f;
                wxVar.A();
                wxVar.u();
                wxVar.r();
                wxVar.a.e();
                break;
            case 15:
                sz szVar = (sz) obj;
                AnimatorSet animatorSet = szVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    szVar.y = null;
                    szVar.H = (byte) 0;
                    pm.h3(new lz(this, null == true ? 1 : 0));
                }
                jq7.e().k(jq7.m1, 512);
                break;
            case 16:
                pz pzVar = (pz) obj;
                AnimatorSet animatorSet2 = pzVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    pzVar.c = null;
                }
                jq7.e().k(jq7.m1, 512);
                break;
            case 17:
                vf0 vf0Var = (vf0) obj;
                vf0Var.setVisibility(8);
                vf0Var.setImageDrawable(null);
                vf0Var.setAlpha(1.0f);
                break;
            case 18:
                kd0 kd0Var = (kd0) ((xc0) obj).l1;
                kd0Var.f = false;
                kd0Var.e.setVisibility(8);
                break;
            case 19:
                ((nd0) obj).setVisibility(8);
                break;
            case 20:
                qd0 qd0Var = (qd0) obj;
                qd0Var.c = false;
                qd0Var.invalidate();
                break;
            case 21:
                be0 be0Var = (be0) obj;
                if (be0Var.f != null) {
                    be0Var.e = 1.0f;
                    be0Var.k();
                    if (be0Var.g) {
                        be0Var.g = false;
                        Runnable runnable2 = be0Var.j;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                    be0Var.d();
                }
                be0Var.f = null;
                break;
            case 22:
                super.onAnimationEnd(animator);
                gh0 gh0Var = (gh0) obj;
                if (!gh0Var.m1) {
                    gh0Var.y0 = false;
                    gh0Var.x0.setVisibility(8);
                    gh0Var.invalidate();
                }
                gh0Var.j0 = false;
                break;
            case 23:
                do0 do0Var = (do0) obj;
                do0Var.b = 1.0f;
                do0Var.invalidate();
                break;
            case 24:
                ((wp0) obj).l0.setVisibility(8);
                break;
            case 25:
                super.onAnimationEnd(animator);
                ((hq0) obj).x = null;
                break;
            case 26:
                lq0 lq0Var = (lq0) obj;
                lq0Var.setVisibility(8);
                lq0Var.a = null;
                break;
            case 27:
                ((sw0) obj).s.setVisibility(8);
                break;
            case 28:
                ((xx0) obj).I.setVisibility(8);
                break;
            default:
                yy0 yy0Var = (yy0) obj;
                if (yy0Var.J == animator) {
                    yy0Var.K = yy0Var.L;
                    Iterator it = yy0Var.M.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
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
                ((kt8) ((s1) obj)).i0.e.c.r = true;
                break;
            case 19:
                ((nd0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
