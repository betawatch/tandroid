// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class u26 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d36 b;

    public /* synthetic */ u26(d36 d36Var, byte b) {
        this.a = b;
        this.b = d36Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d36 d36Var = this.b;
        switch (b) {
            case 0:
                d36Var.d2.setTranslationY(0.0f);
                break;
            default:
                d36Var.g2 = false;
                d36Var.d2.setTranslationY(0.0f);
                d36Var.l0();
                break;
        }
    }
}
