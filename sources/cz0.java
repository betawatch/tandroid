// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.s;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class cz0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cz0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 20:
                ((e52) this.b).a.g0 = null;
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
                hz0 hz0Var = (hz0) obj;
                yy0 yy0Var = hz0Var.a;
                if (yy0Var != null) {
                    yy0Var.b = true;
                    yy0Var.invalidate();
                }
                hz0Var.c0 = hz0Var.b0 ? 1.0f : 0.0f;
                hz0Var.invalidate();
                if (!hz0Var.b0) {
                    hz0Var.V.clear();
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationEnd(animator);
                break;
            case 2:
                ((hb1) obj).x = null;
                break;
            case 3:
                kc1 kc1Var = ((fc1) obj).k0;
                if (kc1Var.j0 == animator) {
                    kc1Var.j0 = null;
                    kc1Var.f.getEditText().setScrollY(kc1Var.f0);
                    break;
                }
                break;
            case 4:
                pg1 pg1Var = (pg1) ((x) obj).b;
                if (animator.equals(pg1Var.V)) {
                    pg1Var.V = null;
                    break;
                }
                break;
            case 5:
                pg1 pg1Var2 = (pg1) obj;
                if (animator.equals(pg1Var2.V)) {
                    pg1Var2.V = null;
                    break;
                }
                break;
            case 6:
                ((mh1) obj).L.setVisibility(8);
                break;
            case 7:
                mi1 mi1Var = (mi1) obj;
                yh1 yh1Var = mi1Var.q0;
                if (yh1Var != null) {
                    if (yh1Var.getParent() != null) {
                        ((ViewGroup) mi1Var.q0.getParent()).removeView(mi1Var.q0);
                    }
                    mi1Var.q0 = null;
                }
                mi1Var.s0 = null;
                super.onAnimationEnd(animator);
                break;
            case 8:
                sp1 sp1Var = (sp1) obj;
                if (sp1Var.a) {
                    sp1Var.d.setTranslationY(0.0f);
                }
                if (sp1Var.b) {
                    sp1Var.e.setTranslationY(0.0f);
                }
                if (sp1Var.f) {
                    sp1Var.h.setTranslationY(0.0f);
                }
                vf0 vf0Var = sp1Var.c;
                if (vf0Var != null) {
                    vf0Var.setTranslationY(0.0f);
                }
                sp1Var.n.a3[1] = null;
                break;
            case 9:
                pr1 pr1Var = (pr1) obj;
                pr1Var.setAnimatedTop(0);
                View view = pr1Var.y2;
                if (view != null && view.getVisibility() == 0) {
                    pr1Var.y2.setTranslationY(((1.0f - pr1Var.getTopViewEnterProgress()) * pr1Var.y2.getLayoutParams().height) + pr1Var.L2);
                }
                pr1Var.D9.V9 = null;
                break;
            case 10:
                ct1 ct1Var = (ct1) ((w5) obj).c;
                s sVar = ct1Var.c.U.u3;
                if (sVar != null) {
                    sVar.setIsMessageTransition(false);
                    ct1Var.c.U.u3.v();
                    ct1Var.c.U.u3.setVisibility(4);
                    break;
                }
                break;
            case 11:
                ct1 ct1Var2 = (ct1) obj;
                et1 et1Var = ct1Var2.c;
                ArrayList arrayList = et1Var.U.K6;
                nb2 nb2Var = ct1Var2.b;
                arrayList.remove(nb2Var);
                View view2 = et1Var.U.fragmentView;
                if (view2 != null) {
                    view2.invalidate();
                    et1Var.U.E0.invalidate();
                }
                nb2Var.setAlpha(1.0f);
                nb2Var.getTransitionParams().y0 = false;
                break;
            case 12:
                ow1 ow1Var = (ow1) obj;
                ow1Var.setAlpha(1.0f);
                ow1Var.setScaleX(1.0f);
                ow1Var.setScaleY(1.0f);
                break;
            case 13:
                ((lx1) obj).f.f0.setVisibility(8);
                break;
            case 14:
                ((oy1) obj).j0 = 1.0f;
                break;
            case 15:
                ((f12) ((g02) obj).d).D0.setVisibility(8);
                break;
            case 16:
                ((i02) obj).d.E0.setVisibility(8);
                break;
            case 17:
                ((z12) obj).W.setVisibility(8);
                break;
            case 18:
                super.onAnimationEnd(animator);
                l32 l32Var = (l32) obj;
                l32Var.O.setVisibility(8);
                l32Var.o();
                l32Var.M = (byte) 0;
                z22 z22Var = l32Var.N;
                z22Var.setAlpha(1.0f);
                z22Var.setScaleX(1.0f);
                z22Var.setScaleY(1.0f);
                z22Var.setTranslationX(0.0f);
                z22Var.invalidate();
                break;
            case 19:
                l32 l32Var2 = ((k32) obj).b0;
                if (l32Var2.W.getTag() == null) {
                    l32Var2.W.setVisibility(4);
                }
                l32Var2.a0 = null;
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((e52) obj).a;
                if (animator.equals(chatAttachAlertPhotoLayout.g0)) {
                    chatAttachAlertPhotoLayout.r0 = true;
                    chatAttachAlertPhotoLayout.g0 = null;
                    break;
                }
                break;
            case 21:
                w52 w52Var = (w52) obj;
                x52 x52Var = w52Var.T;
                x52Var.b0 = null;
                x52Var.c0 = false;
                w52Var.invalidate();
                break;
            case 22:
                u52 u52Var = (u52) obj;
                u52Var.b.R = true;
                u52Var.O.z.invalidate();
                break;
            case 23:
                k72 k72Var = (k72) obj;
                if (k72Var.f0 == animator) {
                    k72Var.f0 = null;
                    k72Var.d0 = false;
                    k72Var.setListTopProgress(1.0f);
                    break;
                }
                break;
            case 24:
                ((m82) obj).w.setVisibility(4);
                break;
            case 25:
                h57 h57Var = (h57) obj;
                h57Var.j = false;
                h57Var.i = false;
                break;
            case 26:
                rc2 rc2Var = (rc2) obj;
                rc2Var.P = 0.0f;
                rc2Var.O = 1.0f;
                View view3 = rc2Var.e0;
                if (view3 != null) {
                    view3.invalidate();
                }
                rc2Var.X.invalidate();
                ko1 ko1Var = rc2Var.c0;
                if (ko1Var != null) {
                    ko1Var.run();
                    rc2Var.c0 = null;
                    break;
                }
                break;
            case 27:
                nd2 nd2Var = (nd2) obj;
                nd2Var.setVisibility(8);
                md2 md2Var = nd2Var.b;
                if (md2Var != null) {
                    nd2Var.removeView(md2Var);
                    nd2Var.b = null;
                }
                nd2Var.e = null;
                break;
            case 28:
                be2 be2Var = (be2) obj;
                uxe uxeVar = be2Var.J1;
                if (uxeVar != null) {
                    if (uxeVar.getParent() != null) {
                        ((ViewGroup) be2Var.J1.getParent()).removeView(be2Var.J1);
                    }
                    be2Var.J1 = null;
                }
                be2Var.L1 = null;
                super.onAnimationEnd(animator);
                break;
            case 29:
                uxe uxeVar2 = (uxe) obj;
                uxeVar2.c = null;
                uxeVar2.a.setShader(null);
                uxeVar2.n = null;
                uxeVar2.r = null;
                uxeVar2.setImageDrawable(null);
                pm.F2(uxeVar2);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                k91 k91Var = (k91) this.b;
                for (int i = 0; i < k91Var.b.getChildCount(); i++) {
                    h91 h91Var = (h91) k91Var.b.getChildAt(i);
                    int i2 = k91Var.T;
                    int i3 = k91Var.U;
                    int i4 = h91.H;
                    h91Var.c(i2, i3);
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
