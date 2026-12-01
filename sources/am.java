// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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
