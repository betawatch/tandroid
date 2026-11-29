// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn b;

    public /* synthetic */ bn(hn hnVar, byte b) {
        this.a = b;
        this.b = hnVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        hn hnVar = this.b;
        switch (b) {
            case 0:
                hnVar.scaleAnimator = null;
                hn.lockPositionChanging = false;
                break;
            case 1:
                hnVar.scaleAnimator = null;
                runnable = hnVar.removedAction;
                if (runnable != null) {
                    runnable2 = hnVar.removedAction;
                    runnable2.run();
                    hnVar.removedAction = null;
                    break;
                }
                break;
            default:
                hnVar.moveAnimator = null;
                break;
        }
    }
}
