// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class le5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne5 b;

    public /* synthetic */ le5(ne5 ne5Var, byte b) {
        this.a = b;
        this.b = ne5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ne5 ne5Var = this.b;
        switch (b) {
            case 0:
                ne5Var.F = false;
                ne5Var.invalidate();
                break;
            case 1:
                me5 me5Var = ne5Var.b0;
                float f = ne5Var.W ? 0.0f : 1.0f;
                ne5Var.a0 = f;
                me5Var.setAlpha(f);
                me5Var.setVisibility(ne5Var.W ? 8 : 0);
                ne5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                ne5Var.H0 = null;
                je5 je5Var = ne5Var.a;
                je5Var.setRotationY(0.0f);
                if (!ne5Var.I0) {
                    je5Var.d.a();
                    break;
                }
                break;
            case 3:
                ne5Var.F = false;
                break;
            default:
                ne5Var.F = false;
                break;
        }
    }
}
