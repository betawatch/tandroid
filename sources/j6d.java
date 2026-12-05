// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class j6d extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k6d b;

    public /* synthetic */ j6d(k6d k6dVar, byte b) {
        this.a = b;
        this.b = k6dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        k6d k6dVar = this.b;
        switch (b) {
            case 0:
                k6dVar.E = null;
                break;
            default:
                k6dVar.E = null;
                break;
        }
    }
}
