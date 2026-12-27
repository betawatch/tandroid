// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class k01 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ k01(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 21:
                ((t82) this.b).a.g0 = null;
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
                p01 p01Var = (p01) obj;
                if (p01Var.J == animator) {
                    p01Var.K = p01Var.L;
                    Iterator it = p01Var.M.iterator();
                    while (it.hasNext()) {
                        ((Runnable) it.next()).run();
                    }
                    break;
                }
                break;
            case 1:
                x01 x01Var = (x01) obj;
                p01 p01Var2 = x01Var.a;
                if (p01Var2 != null) {
                    p01Var2.b = true;
                    p01Var2.invalidate();
                }
                x01Var.c0 = x01Var.b0 ? 1.0f : 0.0f;
                x01Var.invalidate();
                if (!x01Var.b0) {
                    x01Var.V.clear();
                    break;
                }
                break;
            case 2:
            default:
                super.onAnimationEnd(animator);
                break;
            case 3:
                ((id1) obj).x = null;
                break;
            case 4:
                me1 me1Var = ((ge1) obj).k0;
                if (me1Var.j0 == animator) {
                    me1Var.j0 = null;
                    me1Var.f.getEditText().setScrollY(me1Var.f0);
                    break;
                }
                break;
            case 5:
                ti1 ti1Var = (ti1) ((x) obj).b;
                if (animator.equals(ti1Var.V)) {
                    ti1Var.V = null;
                    break;
                }
                break;
            case 6:
                ti1 ti1Var2 = (ti1) obj;
                if (animator.equals(ti1Var2.V)) {
                    ti1Var2.V = null;
                    break;
                }
                break;
            case 7:
                ((qj1) obj).L.setVisibility(8);
                break;
            case 8:
                tk1 tk1Var = (tk1) obj;
                dk1 dk1Var = tk1Var.q0;
                if (dk1Var != null) {
                    if (dk1Var.getParent() != null) {
                        ((ViewGroup) tk1Var.q0.getParent()).removeView(tk1Var.q0);
                    }
                    tk1Var.q0 = null;
                }
                tk1Var.s0 = null;
                super.onAnimationEnd(animator);
                break;
            case 9:
                as1 as1Var = (as1) obj;
                if (as1Var.a) {
                    as1Var.d.setTranslationY(0.0f);
                }
                if (as1Var.b) {
                    as1Var.e.setTranslationY(0.0f);
                }
                if (as1Var.f) {
                    as1Var.h.setTranslationY(0.0f);
                }
                vg0 vg0Var = as1Var.c;
                if (vg0Var != null) {
                    vg0Var.setTranslationY(0.0f);
                }
                as1Var.n.a3[1] = null;
                break;
            case 10:
                du1 du1Var = (du1) obj;
                du1Var.setAnimatedTop(0);
                View view = du1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    du1Var.y2.setTranslationY(((1.0f - du1Var.getTopViewEnterProgress()) * du1Var.y2.getLayoutParams().height) + du1Var.L2);
                }
                du1Var.D9.V9 = null;
                break;
            case 11:
                wv1 wv1Var = (wv1) ((v5) obj).c;
                s sVar = wv1Var.c.U.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    wv1Var.c.U.u3.v();
                    wv1Var.c.U.u3.setVisibility(4);
                    break;
                }
                break;
            case 12:
                wv1 wv1Var2 = (wv1) obj;
                yv1 yv1Var = wv1Var2.c;
                ArrayList arrayList = yv1Var.U.K6;
                vf2 vf2Var = wv1Var2.b;
                arrayList.remove(vf2Var);
                View view2 = yv1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    yv1Var.U.E0.invalidate();
                }
                vf2Var.setAlpha(1.0f);
                vf2Var.getTransitionParams().y0 = false;
                break;
            case 13:
                uz1 uz1Var = (uz1) obj;
                uz1Var.setAlpha(1.0f);
                uz1Var.setScaleX(1.0f);
                uz1Var.setScaleY(1.0f);
                break;
            case 14:
                ((s02) obj).f.f0.setVisibility(8);
                break;
            case 15:
                ((y12) obj).j0 = 1.0f;
                break;
            case 16:
                ((s42) ((q32) obj).d).D0.setVisibility(8);
                break;
            case 17:
                ((t32) obj).d.E0.setVisibility(8);
                break;
            case 18:
                ((m52) obj).W.setVisibility(8);
                break;
            case 19:
                super.onAnimationEnd(animator);
                y62 y62Var = (y62) obj;
                y62Var.O.setVisibility(8);
                y62Var.o();
                y62Var.M = (byte) 0;
                m62 m62Var = y62Var.N;
                m62Var.setAlpha(1.0f);
                m62Var.setScaleX(1.0f);
                m62Var.setScaleY(1.0f);
                m62Var.setTranslationX(0.0f);
                m62Var.invalidate();
                break;
            case 20:
                y62 y62Var2 = ((x62) obj).b0;
                if (y62Var2.W.getTag() == null) {
                    y62Var2.W.setVisibility(4);
                }
                y62Var2.a0 = null;
                break;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((t82) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    break;
                }
                break;
            case 22:
                m92 m92Var = (m92) obj;
                n92 n92Var = m92Var.T;
                n92Var.b0 = null;
                n92Var.c0 = false;
                m92Var.invalidate();
                break;
            case 23:
                k92 k92Var = (k92) obj;
                k92Var.b.R = true;
                k92Var.O.z.invalidate();
                break;
            case 24:
                hb2 hb2Var = (hb2) obj;
                if (hb2Var.f0 == animator) {
                    hb2Var.f0 = null;
                    hb2Var.d0 = false;
                    hb2Var.setListTopProgress(1.0f);
                    break;
                }
                break;
            case 25:
                ((mc2) obj).w.setVisibility(4);
                break;
            case 26:
                bh7 bh7Var = (bh7) obj;
                bh7Var.j = false;
                bh7Var.i = false;
                break;
            case 27:
                dh2 dh2Var = (dh2) obj;
                dh2Var.P = 0.0f;
                dh2Var.O = 1.0f;
                ot1 ot1Var = dh2Var.e0;
                if (ot1Var != null) {
                    ot1Var.invalidate();
                }
                dh2Var.X.invalidate();
                sq1 sq1Var = dh2Var.c0;
                if (sq1Var != null) {
                    sq1Var.run();
                    dh2Var.c0 = null;
                    break;
                }
                break;
            case 28:
                zh2 zh2Var = (zh2) obj;
                zh2Var.setVisibility(8);
                yh2 yh2Var = zh2Var.b;
                if (yh2Var != null) {
                    zh2Var.removeView(yh2Var);
                    zh2Var.b = null;
                }
                zh2Var.e = null;
                break;
            case 29:
                si2 si2Var = (si2) obj;
                gtd gtdVar = si2Var.J1;
                if (gtdVar != null) {
                    if (gtdVar.getParent() != null) {
                        ((ViewGroup) si2Var.J1.getParent()).removeView(si2Var.J1);
                    }
                    si2Var.J1 = null;
                }
                si2Var.L1 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 2:
                hb1 hb1Var = (hb1) this.b;
                for (int i = 0; i < hb1Var.b.getChildCount(); i++) {
                    eb1 eb1Var = (eb1) hb1Var.b.getChildAt(i);
                    int i2 = hb1Var.T;
                    int i3 = hb1Var.U;
                    int i4 = eb1.H;
                    eb1Var.c(i2, i3);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
