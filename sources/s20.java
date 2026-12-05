// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class s20 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g30 b;

    public /* synthetic */ s20(g30 g30Var, byte b) {
        this.a = b;
        this.b = g30Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 2:
                this.b.r2 = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g30 g30Var = this.b;
        switch (b) {
            case 0:
                g30Var.b2 = false;
                break;
            case 1:
                g30Var.X1.setVisibility(4);
                g30Var.Y1.setImageBitmap(null);
                g30Var.b2 = false;
                break;
        }
    }

    private final void a(Animator animator) {
    }
}
