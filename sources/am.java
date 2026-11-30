// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
