// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ox5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ px5 b;

    public /* synthetic */ ox5(px5 px5Var, byte b) {
        this.a = b;
        this.b = px5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        px5 px5Var = this.b;
        switch (b) {
            case 0:
                px5Var.e.T1 = null;
                px5Var.requestLayout();
                break;
            default:
                px5Var.e.T1 = null;
                px5Var.a = false;
                break;
        }
    }
}
