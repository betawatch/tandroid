// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class om5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public om5(qnd qndVar, jg7 jg7Var, vf2 vf2Var, du1 du1Var, qx1 qx1Var) {
        this.f = qndVar;
        this.b = jg7Var;
        this.c = vf2Var;
        this.d = du1Var;
        this.e = qx1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        FrameLayout frameLayout = this.d;
        ViewGroup viewGroup = this.c;
        View view = this.b;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                me meVar = (me) viewGroup;
                WindowManager windowManager = (WindowManager) obj2;
                sm5 sm5Var = (sm5) view;
                if (sm5Var.getParent() != null) {
                    sm5Var.setVisibility(8);
                    meVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(sm5Var);
                    windowManager.removeView(meVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((wa1) obj);
                    break;
                }
                break;
            default:
                qx1 qx1Var = (qx1) obj2;
                qnd qndVar = (qnd) obj;
                qndVar.E.e();
                jg7 jg7Var = (jg7) view;
                jg7Var.a.remove(qndVar);
                jg7Var.a();
                jg7Var.c.invalidate();
                vf2 vf2Var = (vf2) viewGroup;
                vf2Var.setEnterTransitionInProgress(false);
                vf2Var.getTransitionParams().E0.set(vf2Var.getBackgroundDrawableLeft(), vf2Var.getBackgroundDrawableTop(), vf2Var.getBackgroundDrawableRight(), vf2Var.getBackgroundDrawableBottom());
                du1 du1Var = (du1) frameLayout;
                du1Var.setTextTransitionIsRunning(false);
                du1Var.getEditField().setAlpha(1.0f);
                ey1 ey1Var = du1Var.l7;
                if (du1Var.k7) {
                    an.r(ey1Var);
                    ey1Var.run();
                }
                ((jh2[]) qx1Var.g0.b)[0].c.setAlpha(1.0f);
                ((jh2[]) qx1Var.g0.b)[0].d.setAlpha(1.0f);
                ao.release((View) null, qndVar.I);
                break;
        }
    }

    public om5(sm5 sm5Var, me meVar, FrameLayout frameLayout, WindowManager windowManager, wa1 wa1Var) {
        this.b = sm5Var;
        this.c = meVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = wa1Var;
    }
}
