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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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
            case 14:
                mz mzVar = (mz) obj;
                AnimatorSet animatorSet = mzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mzVar.y = null;
                    mzVar.H = (byte) 0;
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
                h0 h0Var = (h0) obj;
                h0Var.R = null;
                h0Var.P = h0Var.Q;
                h0Var.requestLayout();
                break;
            case 1:
                s1 s1Var = (s1) obj;
                ((m79) s1Var).o0.f.c.r = false;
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
                ((xy2) obj).run();
                break;
            case 5:
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    kbVar.j();
                    break;
                }
                break;
            case 6:
                HashMap hashMap = cm.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 7:
                rn rnVar = (rn) obj;
                rnVar.d = null;
                rnVar.b.clear();
                break;
            case 8:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.W1 = null;
                animatedPhoneNumberEditText.U1.clear();
                break;
            case 9:
                super.onAnimationEnd(animator);
                jo joVar = (jo) obj;
                joVar.b();
                joVar.o = null;
                joVar.j = 0.0f;
                joVar.m = 0.0f;
                joVar.l = 0.0f;
                joVar.k = 0.0f;
                joVar.r = 0.0f;
                joVar.q = 0.0f;
                joVar.invalidateSelf();
                Runnable runnable = joVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                joVar.t = null;
                CharSequence charSequence = joVar.u;
                if (charSequence != null) {
                    joVar.t(charSequence, true, joVar.v);
                    joVar.u = null;
                    joVar.v = false;
                    break;
                } else {
                    ao aoVar = joVar.J;
                    if (aoVar != null) {
                        aoVar.run();
                        break;
                    }
                }
                break;
            case 10:
                et etVar = (et) obj;
                Button button = etVar.n;
                ub9 ub9Var = etVar.f;
                if (button == ub9Var) {
                    etVar.e.setVisibility(4);
                    break;
                } else {
                    ub9Var.setVisibility(4);
                    break;
                }
            case 11:
                super.onAnimationEnd(animator);
                eu euVar = (eu) obj;
                if (euVar != null) {
                    euVar.run();
                    break;
                }
                break;
            case 12:
                o oVar = (o) obj;
                Runnable runnable2 = oVar.e0;
                if (runnable2 != null) {
                    runnable2.run();
                    oVar.e0 = null;
                    break;
                }
                break;
            case 13:
                rx rxVar = (rx) obj;
                rxVar.x = 1.0f;
                rxVar.A();
                rxVar.u();
                rxVar.r();
                rxVar.a.e();
                break;
            case 14:
                mz mzVar = (mz) obj;
                AnimatorSet animatorSet = mzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    mzVar.y = null;
                    mzVar.H = (byte) 0;
                    cm.f3(new b1(this, (byte) 28));
                }
                v18.e().k(v18.m1, 512);
                break;
            case 15:
                jz jzVar = (jz) obj;
                AnimatorSet animatorSet2 = jzVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jzVar.c = null;
                }
                v18.e().k(v18.m1, 512);
                break;
            case 16:
                xf0 xf0Var = (xf0) obj;
                xf0Var.setVisibility(8);
                xf0Var.setImageDrawable(null);
                xf0Var.setAlpha(1.0f);
                break;
            case 17:
                id0 id0Var = (id0) ((vc0) obj).l1;
                id0Var.f = false;
                id0Var.e.setVisibility(8);
                break;
            case 18:
                ((md0) obj).setVisibility(8);
                break;
            case 19:
                pd0 pd0Var = (pd0) obj;
                pd0Var.c = false;
                pd0Var.invalidate();
                break;
            case 20:
                ce0 ce0Var = (ce0) obj;
                if (ce0Var.f != null) {
                    ce0Var.e = 1.0f;
                    ce0Var.k();
                    if (ce0Var.g) {
                        ce0Var.g = false;
                        Runnable runnable3 = ce0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    ce0Var.d();
                }
                ce0Var.f = null;
                break;
            case 21:
                super.onAnimationEnd(animator);
                ih0 ih0Var = (ih0) obj;
                if (!ih0Var.m1) {
                    ih0Var.y0 = false;
                    ih0Var.x0.setVisibility(8);
                    ih0Var.invalidate();
                }
                ih0Var.j0 = false;
                break;
            case 22:
                mo0 mo0Var = (mo0) obj;
                mo0Var.b = 1.0f;
                mo0Var.invalidate();
                break;
            case 23:
                ((kq0) obj).l0.setVisibility(8);
                break;
            case 24:
                super.onAnimationEnd(animator);
                ((vq0) obj).x = null;
                break;
            case 25:
                zq0 zq0Var = (zq0) obj;
                zq0Var.setVisibility(8);
                zq0Var.a = null;
                break;
            case 26:
                ((nx0) obj).s.setVisibility(8);
                break;
            case 27:
                ((ty0) obj).I.setVisibility(8);
                break;
            case 28:
                vz0 vz0Var = (vz0) obj;
                if (vz0Var.J == animator) {
                    vz0Var.K = vz0Var.L;
                    Iterator it = vz0Var.M.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    break;
                }
                break;
            default:
                d01 d01Var = (d01) obj;
                vz0 vz0Var2 = d01Var.a;
                if (vz0Var2 != null) {
                    vz0Var2.b = true;
                    vz0Var2.invalidate();
                }
                d01Var.c0 = d01Var.b0 ? 1.0f : 0.0f;
                d01Var.invalidate();
                if (!d01Var.b0) {
                    d01Var.V.clear();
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
                ((m79) ((s1) obj)).o0.f.c.r = true;
                break;
            case 18:
                ((md0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
