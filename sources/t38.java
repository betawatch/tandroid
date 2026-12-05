// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u38 b;

    public /* synthetic */ t38(u38 u38Var, byte b) {
        this.a = b;
        this.b = u38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.K = null;
                u38Var.f.f(new ob7(this, (byte) 26));
                break;
            default:
                u38Var.f.f(new ob7(this, (byte) 27));
                break;
        }
    }
}
