// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class un extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao b;

    public /* synthetic */ un(ao aoVar, byte b) {
        this.a = b;
        this.b = aoVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        ao aoVar = this.b;
        switch (b) {
            case 0:
                aoVar.scaleAnimator = null;
                ao.lockPositionChanging = false;
                break;
            case 1:
                aoVar.scaleAnimator = null;
                runnable = aoVar.removedAction;
                if (runnable != null) {
                    runnable2 = aoVar.removedAction;
                    runnable2.run();
                    aoVar.removedAction = null;
                    break;
                }
                break;
            default:
                aoVar.moveAnimator = null;
                break;
        }
    }
}
