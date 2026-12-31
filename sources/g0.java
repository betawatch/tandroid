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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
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
                tz tzVar = (tz) obj;
                AnimatorSet animatorSet = tzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    tzVar.y = null;
                    tzVar.H = (byte) 0;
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
                ((qw8) s1Var).i0.e.c.r = false;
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
                ((kv2) obj).run();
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
                w09 w09Var = rtVar.f;
                if (button == w09Var) {
                    rtVar.e.setVisibility(4);
                    break;
                } else {
                    w09Var.setVisibility(4);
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
                tz tzVar = (tz) obj;
                AnimatorSet animatorSet = tzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    tzVar.y = null;
                    tzVar.H = (byte) 0;
                    pm.h3(new mz(this, null == true ? 1 : 0));
                }
                ws7.e().k(ws7.m1, 512);
                break;
            case 16:
                qz qzVar = (qz) obj;
                AnimatorSet animatorSet2 = qzVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qzVar.c = null;
                }
                ws7.e().k(ws7.m1, 512);
                break;
            case 17:
                wf0 wf0Var = (wf0) obj;
                wf0Var.setVisibility(8);
                wf0Var.setImageDrawable(null);
                wf0Var.setAlpha(1.0f);
                break;
            case 18:
                ld0 ld0Var = (ld0) ((yc0) obj).l1;
                ld0Var.f = false;
                ld0Var.e.setVisibility(8);
                break;
            case 19:
                ((od0) obj).setVisibility(8);
                break;
            case 20:
                rd0 rd0Var = (rd0) obj;
                rd0Var.c = false;
                rd0Var.invalidate();
                break;
            case 21:
                ce0 ce0Var = (ce0) obj;
                if (ce0Var.f != null) {
                    ce0Var.e = 1.0f;
                    ce0Var.k();
                    if (ce0Var.g) {
                        ce0Var.g = false;
                        Runnable runnable2 = ce0Var.j;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                    ce0Var.d();
                }
                ce0Var.f = null;
                break;
            case 22:
                super.onAnimationEnd(animator);
                hh0 hh0Var = (hh0) obj;
                if (!hh0Var.m1) {
                    hh0Var.y0 = false;
                    hh0Var.x0.setVisibility(8);
                    hh0Var.invalidate();
                }
                hh0Var.j0 = false;
                break;
            case 23:
                go0 go0Var = (go0) obj;
                go0Var.b = 1.0f;
                go0Var.invalidate();
                break;
            case 24:
                ((zp0) obj).l0.setVisibility(8);
                break;
            case 25:
                super.onAnimationEnd(animator);
                ((kq0) obj).x = null;
                break;
            case 26:
                oq0 oq0Var = (oq0) obj;
                oq0Var.setVisibility(8);
                oq0Var.a = null;
                break;
            case 27:
                ((ww0) obj).s.setVisibility(8);
                break;
            case 28:
                ((cy0) obj).I.setVisibility(8);
                break;
            default:
                dz0 dz0Var = (dz0) obj;
                if (dz0Var.J == animator) {
                    dz0Var.K = dz0Var.L;
                    Iterator it = dz0Var.M.iterator();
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
                ((qw8) ((s1) obj)).i0.e.c.r = true;
                break;
            case 19:
                ((od0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
