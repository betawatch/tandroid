// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jn extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pn b;

    public /* synthetic */ jn(pn pnVar, byte b) {
        this.a = b;
        this.b = pnVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        pn pnVar = this.b;
        switch (b) {
            case 0:
                pnVar.scaleAnimator = null;
                pn.lockPositionChanging = false;
                break;
            case 1:
                pnVar.scaleAnimator = null;
                runnable = pnVar.removedAction;
                if (runnable != null) {
                    runnable2 = pnVar.removedAction;
                    runnable2.run();
                    pnVar.removedAction = null;
                    break;
                }
                break;
            default:
                pnVar.moveAnimator = null;
                break;
        }
    }
}
