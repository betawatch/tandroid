// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class re5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public re5(jse jseVar, e77 e77Var, hc2 hc2Var, xr1 xr1Var, wu1 wu1Var) {
        this.f = jseVar;
        this.b = e77Var;
        this.c = hc2Var;
        this.d = xr1Var;
        this.e = wu1Var;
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
                ke keVar = (ke) viewGroup;
                WindowManager windowManager = (WindowManager) obj2;
                ue5 ue5Var = (ue5) view;
                if (ue5Var.getParent() != null) {
                    ue5Var.setVisibility(8);
                    keVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(ue5Var);
                    windowManager.removeView(keVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((h91) obj);
                    break;
                }
                break;
            default:
                wu1 wu1Var = (wu1) obj2;
                jse jseVar = (jse) obj;
                jseVar.E.e();
                e77 e77Var = (e77) view;
                ((ArrayList) e77Var.b).remove(jseVar);
                e77Var.a();
                ((ViewGroup) e77Var.d).invalidate();
                hc2 hc2Var = (hc2) viewGroup;
                hc2Var.setEnterTransitionInProgress(false);
                hc2Var.getTransitionParams().E0.set(hc2Var.getBackgroundDrawableLeft(), hc2Var.getBackgroundDrawableTop(), hc2Var.getBackgroundDrawableRight(), hc2Var.getBackgroundDrawableBottom());
                xr1 xr1Var = (xr1) frameLayout;
                xr1Var.setTextTransitionIsRunning(false);
                xr1Var.getEditField().setAlpha(1.0f);
                jv1 jv1Var = xr1Var.l7;
                if (xr1Var.k7) {
                    pm.r(jv1Var);
                    jv1Var.run();
                }
                ((sd2[]) wu1Var.g0.b)[0].c.setAlpha(1.0f);
                ((sd2[]) wu1Var.g0.b)[0].d.setAlpha(1.0f);
                pn.release((View) null, jseVar.I);
                break;
        }
    }

    public re5(ue5 ue5Var, ke keVar, FrameLayout frameLayout, WindowManager windowManager, h91 h91Var) {
        this.b = ue5Var;
        this.c = keVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = h91Var;
    }
}
