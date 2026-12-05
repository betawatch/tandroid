// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class qx9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx9 b;

    public /* synthetic */ qx9(wx9 wx9Var, byte b) {
        this.a = b;
        this.b = wx9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wx9 wx9Var = this.b;
        switch (b) {
            case 0:
                wx9Var.Y = null;
                break;
            case 1:
                wx9Var.V = null;
                break;
            default:
                wx9Var.p0 = null;
                break;
        }
    }
}
