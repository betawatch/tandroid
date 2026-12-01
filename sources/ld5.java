// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ld5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public ld5(pqb pqbVar, a77 a77Var, yc2 yc2Var, as1 as1Var, ov1 ov1Var) {
        this.f = pqbVar;
        this.b = a77Var;
        this.c = yc2Var;
        this.d = as1Var;
        this.e = ov1Var;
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
                yc ycVar = (yc) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                pd5 pd5Var = (pd5) view;
                if (pd5Var.getParent() != null) {
                    pd5Var.setVisibility(8);
                    ycVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(pd5Var);
                    windowManager.removeView(ycVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((l81) obj2);
                    break;
                }
                break;
            default:
                pqb pqbVar = (pqb) obj2;
                pqbVar.E.e();
                a77 a77Var = (a77) view;
                a77Var.a.remove(pqbVar);
                a77Var.a();
                a77Var.c.invalidate();
                yc2 yc2Var = (yc2) viewGroup;
                yc2Var.setEnterTransitionInProgress(false);
                yc2Var.getTransitionParams().E0.set(yc2Var.getBackgroundDrawableLeft(), yc2Var.getBackgroundDrawableTop(), yc2Var.getBackgroundDrawableRight(), yc2Var.getBackgroundDrawableBottom());
                as1 as1Var = (as1) frameLayout;
                as1Var.setTextTransitionIsRunning(false);
                as1Var.getEditField().setAlpha(1.0f);
                ov1 ov1Var = (ov1) obj;
                ((je2[]) ov1Var.c0.b)[0].c.setAlpha(1.0f);
                ((je2[]) ov1Var.c0.b)[0].d.setAlpha(1.0f);
                gm.release((View) null, pqbVar.I);
                break;
        }
    }

    public ld5(pd5 pd5Var, yc ycVar, FrameLayout frameLayout, WindowManager windowManager, l81 l81Var) {
        this.b = pd5Var;
        this.c = ycVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = l81Var;
    }
}
