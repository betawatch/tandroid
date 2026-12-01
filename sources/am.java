// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class am extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gm b;

    public /* synthetic */ am(gm gmVar, byte b) {
        this.a = b;
        this.b = gmVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        gm gmVar = this.b;
        switch (b) {
            case 0:
                gmVar.scaleAnimator = null;
                gm.lockPositionChanging = false;
                break;
            case 1:
                gmVar.scaleAnimator = null;
                runnable = gmVar.removedAction;
                if (runnable != null) {
                    runnable2 = gmVar.removedAction;
                    runnable2.run();
                    gmVar.removedAction = null;
                    break;
                }
                break;
            default:
                gmVar.moveAnimator = null;
                break;
        }
    }
}
