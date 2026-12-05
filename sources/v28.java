// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class v28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za9 b;

    public /* synthetic */ v28(za9 za9Var, byte b) {
        this.a = b;
        this.b = za9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        za9 za9Var = this.b;
        switch (b) {
            case 0:
                pl.D2(za9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                za9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                za9Var.R = null;
                za9Var.o0 = 0.0f;
                za9Var.m0 = null;
                za9Var.invalidate();
                break;
        }
    }
}
