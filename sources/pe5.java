// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class pe5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ue5 b;

    public /* synthetic */ pe5(ue5 ue5Var, byte b) {
        this.a = b;
        this.b = ue5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ue5 ue5Var = this.b;
        switch (b) {
            case 0:
                ue5Var.b.setVisibility(8);
                ue5Var.F = false;
                ue5Var.G = 0.0f;
                break;
            default:
                ue5Var.e.setVisibility(8);
                break;
        }
    }
}
