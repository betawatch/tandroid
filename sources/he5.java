// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class he5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ View b;
    public final /* synthetic */ ViewGroup c;
    public final /* synthetic */ FrameLayout d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public he5(irb irbVar, v77 v77Var, md2 md2Var, os1 os1Var, cw1 cw1Var) {
        this.f = irbVar;
        this.b = v77Var;
        this.c = md2Var;
        this.d = os1Var;
        this.e = cw1Var;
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
                hd hdVar = (hd) viewGroup;
                WindowManager windowManager = (WindowManager) obj;
                le5 le5Var = (le5) view;
                if (le5Var.getParent() != null) {
                    le5Var.setVisibility(8);
                    hdVar.setVisibility(8);
                    frameLayout.setVisibility(8);
                    windowManager.removeView(le5Var);
                    windowManager.removeView(hdVar);
                    windowManager.removeView(frameLayout);
                    windowManager.removeView((y81) obj2);
                    break;
                }
                break;
            default:
                irb irbVar = (irb) obj2;
                irbVar.E.e();
                v77 v77Var = (v77) view;
                v77Var.a.remove(irbVar);
                v77Var.a();
                v77Var.c.invalidate();
                md2 md2Var = (md2) viewGroup;
                md2Var.setEnterTransitionInProgress(false);
                md2Var.getTransitionParams().E0.set(md2Var.getBackgroundDrawableLeft(), md2Var.getBackgroundDrawableTop(), md2Var.getBackgroundDrawableRight(), md2Var.getBackgroundDrawableBottom());
                os1 os1Var = (os1) frameLayout;
                os1Var.setTextTransitionIsRunning(false);
                os1Var.getEditField().setAlpha(1.0f);
                cw1 cw1Var = (cw1) obj;
                ((xe2[]) cw1Var.c0.b)[0].c.setAlpha(1.0f);
                ((xe2[]) cw1Var.c0.b)[0].d.setAlpha(1.0f);
                pm.release((View) null, irbVar.I);
                break;
        }
    }

    public he5(le5 le5Var, hd hdVar, FrameLayout frameLayout, WindowManager windowManager, y81 y81Var) {
        this.b = le5Var;
        this.c = hdVar;
        this.d = frameLayout;
        this.e = windowManager;
        this.f = y81Var;
    }
}
