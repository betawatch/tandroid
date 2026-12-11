// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class um extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an b;

    public /* synthetic */ um(an anVar, byte b) {
        this.a = b;
        this.b = anVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        an anVar = this.b;
        switch (b) {
            case 0:
                anVar.scaleAnimator = null;
                an.lockPositionChanging = false;
                break;
            case 1:
                anVar.scaleAnimator = null;
                runnable = anVar.removedAction;
                if (runnable != null) {
                    runnable2 = anVar.removedAction;
                    runnable2.run();
                    anVar.removedAction = null;
                    break;
                }
                break;
            default:
                anVar.moveAnimator = null;
                break;
        }
    }
}
