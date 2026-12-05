// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ hb4 a;

    public fb4(hb4 hb4Var) {
        this.a = hb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hb4 hb4Var = this.a;
        if (hb4Var.r) {
            hb4Var.d.setVisibility(4);
        } else {
            hb4Var.e.setVisibility(4);
        }
    }
}
