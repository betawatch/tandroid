// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n7a extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p7a b;

    public /* synthetic */ n7a(p7a p7aVar, byte b) {
        this.a = b;
        this.b = p7aVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                p7aVar.J = null;
                break;
            case 1:
                super.onAnimationEnd(animator);
                p7aVar.J = null;
                break;
            default:
                super.onAnimationEnd(animator);
                p7aVar.O = 0.0f;
                p7aVar.J = null;
                p7aVar.N = false;
                p7aVar.d(true, false);
                break;
        }
    }
}
