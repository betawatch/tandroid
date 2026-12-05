// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qe8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ se8 b;

    public /* synthetic */ qe8(se8 se8Var, byte b) {
        this.a = b;
        this.b = se8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        se8 se8Var = this.b;
        switch (b) {
            case 0:
                se8Var.s = null;
                break;
            default:
                se8Var.w = null;
                break;
        }
    }
}
