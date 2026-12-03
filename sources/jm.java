// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class jm extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm b;

    public /* synthetic */ jm(pm pmVar, byte b) {
        this.a = b;
        this.b = pmVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        pm pmVar = this.b;
        switch (b) {
            case 0:
                pmVar.scaleAnimator = null;
                pm.lockPositionChanging = false;
                break;
            case 1:
                pmVar.scaleAnimator = null;
                runnable = pmVar.removedAction;
                if (runnable != null) {
                    runnable2 = pmVar.removedAction;
                    runnable2.run();
                    pmVar.removedAction = null;
                    break;
                }
                break;
            default:
                pmVar.moveAnimator = null;
                break;
        }
    }
}
