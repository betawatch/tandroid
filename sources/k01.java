// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                ((u82) this.b).a.g0 = null;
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
                ((jd1) obj).x = null;
                break;
            case 4:
                ne1 ne1Var = ((he1) obj).k0;
                if (ne1Var.j0 == animator) {
                    ne1Var.j0 = null;
                    ne1Var.f.getEditText().setScrollY(ne1Var.f0);
                    break;
                }
                break;
            case 5:
                ui1 ui1Var = (ui1) ((x) obj).b;
                if (animator.equals(ui1Var.V)) {
                    ui1Var.V = null;
                    break;
                }
                break;
            case 6:
                ui1 ui1Var2 = (ui1) obj;
                if (animator.equals(ui1Var2.V)) {
                    ui1Var2.V = null;
                    break;
                }
                break;
            case 7:
                ((rj1) obj).L.setVisibility(8);
                break;
            case 8:
                uk1 uk1Var = (uk1) obj;
                ek1 ek1Var = uk1Var.q0;
                if (ek1Var != null) {
                    if (ek1Var.getParent() != null) {
                        ((ViewGroup) uk1Var.q0.getParent()).removeView(uk1Var.q0);
                    }
                    uk1Var.q0 = null;
                }
                uk1Var.s0 = null;
                super.onAnimationEnd(animator);
                break;
            case 9:
                bs1 bs1Var = (bs1) obj;
                if (bs1Var.a) {
                    bs1Var.d.setTranslationY(0.0f);
                }
                if (bs1Var.b) {
                    bs1Var.e.setTranslationY(0.0f);
                }
                if (bs1Var.f) {
                    bs1Var.h.setTranslationY(0.0f);
                }
                vg0 vg0Var = bs1Var.c;
                if (vg0Var != null) {
                    vg0Var.setTranslationY(0.0f);
                }
                bs1Var.n.a3[1] = null;
                break;
            case 10:
                eu1 eu1Var = (eu1) obj;
                eu1Var.setAnimatedTop(0);
                View view = eu1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    eu1Var.y2.setTranslationY(((1.0f - eu1Var.getTopViewEnterProgress()) * eu1Var.y2.getLayoutParams().height) + eu1Var.L2);
                }
                eu1Var.D9.V9 = null;
                break;
            case 11:
                xv1 xv1Var = (xv1) ((v5) obj).c;
                s sVar = xv1Var.c.U.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    xv1Var.c.U.u3.v();
                    xv1Var.c.U.u3.setVisibility(4);
                    break;
                }
                break;
            case 12:
                xv1 xv1Var2 = (xv1) obj;
                zv1 zv1Var = xv1Var2.c;
                ArrayList arrayList = zv1Var.U.K6;
                wf2 wf2Var = xv1Var2.b;
                arrayList.remove(wf2Var);
                View view2 = zv1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    zv1Var.U.E0.invalidate();
                }
                wf2Var.setAlpha(1.0f);
                wf2Var.getTransitionParams().y0 = false;
                break;
            case 13:
                vz1 vz1Var = (vz1) obj;
                vz1Var.setAlpha(1.0f);
                vz1Var.setScaleX(1.0f);
                vz1Var.setScaleY(1.0f);
                break;
            case 14:
                ((t02) obj).f.f0.setVisibility(8);
                break;
            case 15:
                ((z12) obj).j0 = 1.0f;
                break;
            case 16:
                ((t42) ((r32) obj).d).D0.setVisibility(8);
                break;
            case 17:
                ((u32) obj).d.E0.setVisibility(8);
                break;
            case 18:
                ((n52) obj).W.setVisibility(8);
                break;
            case 19:
                super.onAnimationEnd(animator);
                z62 z62Var = (z62) obj;
                z62Var.O.setVisibility(8);
                z62Var.o();
                z62Var.M = (byte) 0;
                n62 n62Var = z62Var.N;
                n62Var.setAlpha(1.0f);
                n62Var.setScaleX(1.0f);
                n62Var.setScaleY(1.0f);
                n62Var.setTranslationX(0.0f);
                n62Var.invalidate();
                break;
            case 20:
                z62 z62Var2 = ((y62) obj).b0;
                if (z62Var2.W.getTag() == null) {
                    z62Var2.W.setVisibility(4);
                }
                z62Var2.a0 = null;
                break;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u82) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    break;
                }
                break;
            case 22:
                n92 n92Var = (n92) obj;
                o92 o92Var = n92Var.T;
                o92Var.b0 = null;
                o92Var.c0 = false;
                n92Var.invalidate();
                break;
            case 23:
                l92 l92Var = (l92) obj;
                l92Var.b.R = true;
                l92Var.O.z.invalidate();
                break;
            case 24:
                ib2 ib2Var = (ib2) obj;
                if (ib2Var.f0 == animator) {
                    ib2Var.f0 = null;
                    ib2Var.d0 = false;
                    ib2Var.setListTopProgress(1.0f);
                    break;
                }
                break;
            case 25:
                ((nc2) obj).w.setVisibility(4);
                break;
            case 26:
                ph7 ph7Var = (ph7) obj;
                ph7Var.j = false;
                ph7Var.i = false;
                break;
            case 27:
                eh2 eh2Var = (eh2) obj;
                eh2Var.P = 0.0f;
                eh2Var.O = 1.0f;
                pt1 pt1Var = eh2Var.e0;
                if (pt1Var != null) {
                    pt1Var.invalidate();
                }
                eh2Var.X.invalidate();
                tq1 tq1Var = eh2Var.c0;
                if (tq1Var != null) {
                    tq1Var.run();
                    eh2Var.c0 = null;
                    break;
                }
                break;
            case 28:
                ai2 ai2Var = (ai2) obj;
                ai2Var.setVisibility(8);
                zh2 zh2Var = ai2Var.b;
                if (zh2Var != null) {
                    ai2Var.removeView(zh2Var);
                    ai2Var.b = null;
                }
                ai2Var.e = null;
                break;
            case 29:
                ti2 ti2Var = (ti2) obj;
                pud pudVar = ti2Var.J1;
                if (pudVar != null) {
                    if (pudVar.getParent() != null) {
                        ((ViewGroup) ti2Var.J1.getParent()).removeView(ti2Var.J1);
                    }
                    ti2Var.J1 = null;
                }
                ti2Var.L1 = null;
                super.onAnimationEnd(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 2:
                ib1 ib1Var = (ib1) this.b;
                for (int i = 0; i < ib1Var.b.getChildCount(); i++) {
                    fb1 fb1Var = (fb1) ib1Var.b.getChildAt(i);
                    int i2 = ib1Var.T;
                    int i3 = ib1Var.U;
                    int i4 = fb1.H;
                    fb1Var.c(i2, i3);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
