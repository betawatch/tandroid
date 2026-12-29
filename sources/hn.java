// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nn b;

    public /* synthetic */ hn(nn nnVar, byte b) {
        this.a = b;
        this.b = nnVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        nn nnVar = this.b;
        switch (b) {
            case 0:
                nnVar.scaleAnimator = null;
                nn.lockPositionChanging = false;
                break;
            case 1:
                nnVar.scaleAnimator = null;
                runnable = nnVar.removedAction;
                if (runnable != null) {
                    runnable2 = nnVar.removedAction;
                    runnable2.run();
                    nnVar.removedAction = null;
                    break;
                }
                break;
            default:
                nnVar.moveAnimator = null;
                break;
        }
    }
}
