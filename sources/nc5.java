// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public nc5(hpb hpbVar, r12 r12Var, fc2 fc2Var, pr1 pr1Var, cv1 cv1Var) {
        this.f = hpbVar;
        this.b = r12Var;
        this.c = fc2Var;
        this.d = pr1Var;
        this.e = cv1Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        Object obj = this.e;
        FrameLayout frameLayout = this.d;
        ViewGroup viewGroup = this.c;
        View view = this.b;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                zc zcVar = (zc) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                rc5 rc5Var = (rc5) view;
                if (rc5Var.getParent() != null) {
                    rc5Var.setVisibility(8);
                    zcVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(rc5Var);
                    windowManager.removeView(zcVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((a81) obj2);
                    break;
                }
                break;
            default:
                hpb hpbVar = (hpb) obj2;
                hpbVar.E.e();
                r12 r12Var = (r12) view;
                ((ArrayList) r12Var.c).remove(hpbVar);
                r12Var.a();
                ((ViewGroup) r12Var.d).invalidate();
                fc2 fc2Var = (fc2) viewGroup;
                fc2Var.setEnterTransitionInProgress(false);
                fc2Var.getTransitionParams().E0.set(fc2Var.getBackgroundDrawableLeft(), fc2Var.getBackgroundDrawableTop(), fc2Var.getBackgroundDrawableRight(), fc2Var.getBackgroundDrawableBottom());
                pr1 pr1Var = (pr1) frameLayout;
                pr1Var.setTextTransitionIsRunning(false);
                pr1Var.getEditField().setAlpha(1.0f);
                cv1 cv1Var = (cv1) obj;
                ((pd2[]) cv1Var.c0.b)[0].c.setAlpha(1.0f);
                ((pd2[]) cv1Var.c0.b)[0].d.setAlpha(1.0f);
                hm.release((View) null, hpbVar.I);
                break;
        }
    }

    public nc5(rc5 rc5Var, zc zcVar, FrameLayout frameLayout, WindowManager windowManager, a81 a81Var) {
        this.b = rc5Var;
        this.c = zcVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = a81Var;
    }
}
