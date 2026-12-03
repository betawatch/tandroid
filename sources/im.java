// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class im extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ om b;

    public /* synthetic */ im(om omVar, byte b) {
        this.a = b;
        this.b = omVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        om omVar = this.b;
        switch (b) {
            case 0:
                omVar.scaleAnimator = null;
                om.lockPositionChanging = false;
                break;
            case 1:
                omVar.scaleAnimator = null;
                runnable = omVar.removedAction;
                if (runnable != null) {
                    runnable2 = omVar.removedAction;
                    runnable2.run();
                    omVar.removedAction = null;
                    break;
                }
                break;
            default:
                omVar.moveAnimator = null;
                break;
        }
    }
}
