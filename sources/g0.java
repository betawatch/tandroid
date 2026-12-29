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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                xz xzVar = (xz) obj;
                AnimatorSet animatorSet = xzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xzVar.y = null;
                    xzVar.H = (byte) 0;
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
                ((t19) s1Var).i0.e.c.r = false;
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
                    if (!(childAt instanceof j8)) {
                        childAt.setTranslationY(0.0f);
                        childAt.setAlpha(childAt.isEnabled() ? 1.0f : 0.5f);
                    }
                }
                break;
            case 4:
                ((zw2) obj).run();
                break;
            case 5:
                ib ibVar = (ib) obj;
                if (!ibVar.e) {
                    ibVar.j();
                    break;
                }
                break;
            case 6:
                jc jcVar = (jc) obj;
                if (jcVar.d == animator) {
                    jcVar.d = null;
                    jcVar.a();
                    break;
                }
                break;
            case 7:
                ((sc) obj).h = 0.0f;
                break;
            case 8:
                HashMap hashMap = nm.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 9:
                co coVar = (co) obj;
                coVar.d = null;
                coVar.b.clear();
                break;
            case 10:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.W1 = null;
                animatedPhoneNumberEditText.U1.clear();
                break;
            case 11:
                super.onAnimationEnd(animator);
                uo uoVar = (uo) obj;
                uoVar.b();
                uoVar.o = null;
                uoVar.j = 0.0f;
                uoVar.m = 0.0f;
                uoVar.l = 0.0f;
                uoVar.k = 0.0f;
                uoVar.r = 0.0f;
                uoVar.q = 0.0f;
                uoVar.invalidateSelf();
                Runnable runnable = uoVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                uoVar.t = null;
                CharSequence charSequence = uoVar.u;
                if (charSequence != null) {
                    uoVar.t(charSequence, true, uoVar.v);
                    uoVar.u = null;
                    uoVar.v = false;
                    break;
                } else {
                    mo moVar = uoVar.J;
                    if (moVar != null) {
                        moVar.run();
                        break;
                    }
                }
                break;
            case 12:
                pt ptVar = (pt) obj;
                Button button = ptVar.n;
                d69 d69Var = ptVar.f;
                if (button == d69Var) {
                    ptVar.e.setVisibility(4);
                    break;
                } else {
                    d69Var.setVisibility(4);
                    break;
                }
            case 13:
                super.onAnimationEnd(animator);
                ou ouVar = (ou) obj;
                if (ouVar != null) {
                    ouVar.run();
                    break;
                }
                break;
            case 14:
                ay ayVar = (ay) obj;
                ayVar.x = 1.0f;
                ayVar.A();
                ayVar.u();
                ayVar.r();
                ayVar.a.e();
                break;
            case 15:
                xz xzVar = (xz) obj;
                AnimatorSet animatorSet = xzVar.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    xzVar.y = null;
                    xzVar.H = (byte) 0;
                    nm.h3(new qz(this, null == true ? 1 : 0));
                }
                ex7.e().k(ex7.m1, 512);
                break;
            case 16:
                uz uzVar = (uz) obj;
                AnimatorSet animatorSet2 = uzVar.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    uzVar.c = null;
                }
                ex7.e().k(ex7.m1, 512);
                break;
            case 17:
                cg0 cg0Var = (cg0) obj;
                cg0Var.setVisibility(8);
                cg0Var.setImageDrawable(null);
                cg0Var.setAlpha(1.0f);
                break;
            case 18:
                qd0 qd0Var = (qd0) ((dd0) obj).l1;
                qd0Var.f = false;
                qd0Var.e.setVisibility(8);
                break;
            case 19:
                ((td0) obj).setVisibility(8);
                break;
            case 20:
                wd0 wd0Var = (wd0) obj;
                wd0Var.c = false;
                wd0Var.invalidate();
                break;
            case 21:
                he0 he0Var = (he0) obj;
                if (he0Var.f != null) {
                    he0Var.e = 1.0f;
                    he0Var.k();
                    if (he0Var.g) {
                        he0Var.g = false;
                        Runnable runnable2 = he0Var.j;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }
                    he0Var.d();
                }
                he0Var.f = null;
                break;
            case 22:
                super.onAnimationEnd(animator);
                nh0 nh0Var = (nh0) obj;
                if (!nh0Var.m1) {
                    nh0Var.y0 = false;
                    nh0Var.x0.setVisibility(8);
                    nh0Var.invalidate();
                }
                nh0Var.j0 = false;
                break;
            case 23:
                mo0 mo0Var = (mo0) obj;
                mo0Var.b = 1.0f;
                mo0Var.invalidate();
                break;
            case 24:
                ((hq0) obj).l0.setVisibility(8);
                break;
            case 25:
                super.onAnimationEnd(animator);
                ((sq0) obj).x = null;
                break;
            case 26:
                wq0 wq0Var = (wq0) obj;
                wq0Var.setVisibility(8);
                wq0Var.a = null;
                break;
            case 27:
                ((hx0) obj).s.setVisibility(8);
                break;
            case 28:
                ((ny0) obj).I.setVisibility(8);
                break;
            default:
                oz0 oz0Var = (oz0) obj;
                if (oz0Var.J == animator) {
                    oz0Var.K = oz0Var.L;
                    Iterator it = oz0Var.M.iterator();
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
                ((t19) ((s1) obj)).i0.e.c.r = true;
                break;
            case 19:
                ((td0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
