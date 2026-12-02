// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
