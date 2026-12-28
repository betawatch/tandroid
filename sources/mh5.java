// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class mh5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public mh5(lge lgeVar, z97 z97Var, od2 od2Var, rs1 rs1Var, yv1 yv1Var) {
        this.f = lgeVar;
        this.b = z97Var;
        this.c = od2Var;
        this.d = rs1Var;
        this.e = yv1Var;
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
                ie ieVar = (ie) viewGroup;
                WindowManager windowManager = (WindowManager) obj2;
                ph5 ph5Var = (ph5) view;
                if (ph5Var.getParent() != null) {
                    ph5Var.setVisibility(8);
                    ieVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(ph5Var);
                    windowManager.removeView(ieVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((s91) obj);
                    break;
                }
                break;
            default:
                yv1 yv1Var = (yv1) obj2;
                lge lgeVar = (lge) obj;
                lgeVar.E.e();
                z97 z97Var = (z97) view;
                ((ArrayList) z97Var.c).remove(lgeVar);
                z97Var.a();
                ((ViewGroup) z97Var.d).invalidate();
                od2 od2Var = (od2) viewGroup;
                od2Var.setEnterTransitionInProgress(false);
                od2Var.getTransitionParams().E0.set(od2Var.getBackgroundDrawableLeft(), od2Var.getBackgroundDrawableTop(), od2Var.getBackgroundDrawableRight(), od2Var.getBackgroundDrawableBottom());
                rs1 rs1Var = (rs1) frameLayout;
                rs1Var.setTextTransitionIsRunning(false);
                rs1Var.getEditField().setAlpha(1.0f);
                lw1 lw1Var = rs1Var.l7;
                if (rs1Var.k7) {
                    nm.r(lw1Var);
                    lw1Var.run();
                }
                ((bf2[]) yv1Var.g0.b)[0].c.setAlpha(1.0f);
                ((bf2[]) yv1Var.g0.b)[0].d.setAlpha(1.0f);
                nn.release((View) null, lgeVar.I);
                break;
        }
    }

    public mh5(ph5 ph5Var, ie ieVar, FrameLayout frameLayout, WindowManager windowManager, s91 s91Var) {
        this.b = ph5Var;
        this.c = ieVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = s91Var;
    }
}
