// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class om extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ um b;

    public /* synthetic */ om(um umVar, byte b) {
        this.a = b;
        this.b = umVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Runnable runnable;
        Runnable runnable2;
        byte b = this.a;
        um umVar = this.b;
        switch (b) {
            case 0:
                umVar.scaleAnimator = null;
                um.lockPositionChanging = false;
                break;
            case 1:
                umVar.scaleAnimator = null;
                runnable = umVar.removedAction;
                if (runnable != null) {
                    runnable2 = umVar.removedAction;
                    runnable2.run();
                    umVar.removedAction = null;
                    break;
                }
                break;
            default:
                umVar.moveAnimator = null;
                break;
        }
    }
}
