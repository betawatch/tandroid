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
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.o;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
            case 16:
                o00 o00Var = (o00) obj;
                AnimatorSet animatorSet = o00Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    o00Var.y = null;
                    o00Var.H = (byte) 0;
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
                ((y89) s1Var).i0.e.c.r = false;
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
                ((a03) obj).run();
                break;
            case 5:
                kb kbVar = (kb) obj;
                if (!kbVar.e) {
                    kbVar.j();
                    break;
                }
                break;
            case 6:
                mc mcVar = (mc) obj;
                if (mcVar.d == animator) {
                    mcVar.d = null;
                    mcVar.a();
                    break;
                }
                break;
            case 7:
                ((wc) obj).h = 0.0f;
                break;
            case 8:
                HashMap hashMap = cn.m0;
                if (hashMap != null) {
                    hashMap.remove((Window) obj);
                    break;
                }
                break;
            case 9:
                so soVar = (so) obj;
                soVar.d = null;
                soVar.b.clear();
                break;
            case 10:
                AnimatedPhoneNumberEditText animatedPhoneNumberEditText = (AnimatedPhoneNumberEditText) obj;
                animatedPhoneNumberEditText.W1 = null;
                animatedPhoneNumberEditText.U1.clear();
                break;
            case 11:
                super.onAnimationEnd(animator);
                jp jpVar = (jp) obj;
                jpVar.b();
                jpVar.o = null;
                jpVar.j = 0.0f;
                jpVar.m = 0.0f;
                jpVar.l = 0.0f;
                jpVar.k = 0.0f;
                jpVar.r = 0.0f;
                jpVar.q = 0.0f;
                jpVar.invalidateSelf();
                Runnable runnable = jpVar.c0;
                if (runnable != null) {
                    runnable.run();
                }
                jpVar.t = null;
                CharSequence charSequence = jpVar.u;
                if (charSequence != null) {
                    jpVar.t(charSequence, true, jpVar.v);
                    jpVar.u = null;
                    jpVar.v = false;
                    break;
                } else {
                    bp bpVar = jpVar.J;
                    if (bpVar != null) {
                        bpVar.run();
                        break;
                    }
                }
                break;
            case 12:
                fu fuVar = (fu) obj;
                Button button = fuVar.n;
                md9 md9Var = fuVar.f;
                if (button == md9Var) {
                    fuVar.e.setVisibility(4);
                    break;
                } else {
                    md9Var.setVisibility(4);
                    break;
                }
            case 13:
                super.onAnimationEnd(animator);
                ev evVar = (ev) obj;
                if (evVar != null) {
                    evVar.run();
                    break;
                }
                break;
            case 14:
                o oVar = (o) obj;
                Runnable runnable2 = oVar.e0;
                if (runnable2 != null) {
                    runnable2.run();
                    oVar.e0 = null;
                    break;
                }
                break;
            case 15:
                sy syVar = (sy) obj;
                syVar.x = 1.0f;
                syVar.A();
                syVar.u();
                syVar.r();
                syVar.a.e();
                break;
            case 16:
                o00 o00Var = (o00) obj;
                AnimatorSet animatorSet = o00Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    o00Var.y = null;
                    o00Var.H = (byte) 0;
                    cn.g3(new h00(this, null == true ? 1 : 0));
                }
                j38.e().k(j38.m1, 512);
                break;
            case 17:
                l00 l00Var = (l00) obj;
                AnimatorSet animatorSet2 = l00Var.c;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l00Var.c = null;
                }
                j38.e().k(j38.m1, 512);
                break;
            case 18:
                yg0 yg0Var = (yg0) obj;
                yg0Var.setVisibility(8);
                yg0Var.setImageDrawable(null);
                yg0Var.setAlpha(1.0f);
                break;
            case 19:
                ie0 ie0Var = (ie0) ((vd0) obj).l1;
                ie0Var.f = false;
                ie0Var.e.setVisibility(8);
                break;
            case 20:
                ((me0) obj).setVisibility(8);
                break;
            case 21:
                pe0 pe0Var = (pe0) obj;
                pe0Var.c = false;
                pe0Var.invalidate();
                break;
            case 22:
                cf0 cf0Var = (cf0) obj;
                if (cf0Var.f != null) {
                    cf0Var.e = 1.0f;
                    cf0Var.k();
                    if (cf0Var.g) {
                        cf0Var.g = false;
                        Runnable runnable3 = cf0Var.j;
                        if (runnable3 != null) {
                            runnable3.run();
                        }
                    }
                    cf0Var.d();
                }
                cf0Var.f = null;
                break;
            case 23:
                super.onAnimationEnd(animator);
                ji0 ji0Var = (ji0) obj;
                if (!ji0Var.m1) {
                    ji0Var.y0 = false;
                    ji0Var.x0.setVisibility(8);
                    ji0Var.invalidate();
                }
                ji0Var.j0 = false;
                break;
            case 24:
                mp0 mp0Var = (mp0) obj;
                mp0Var.b = 1.0f;
                mp0Var.invalidate();
                break;
            case 25:
                ((kr0) obj).l0.setVisibility(8);
                break;
            case 26:
                super.onAnimationEnd(animator);
                ((vr0) obj).x = null;
                break;
            case 27:
                zr0 zr0Var = (zr0) obj;
                zr0Var.setVisibility(8);
                zr0Var.a = null;
                break;
            case 28:
                ((my0) obj).s.setVisibility(8);
                break;
            default:
                ((sz0) obj).I.setVisibility(8);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 1:
                ((y89) ((s1) obj)).i0.e.c.r = true;
                break;
            case 20:
                ((me0) obj).setVisibility(0);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
