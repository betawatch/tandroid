// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ra8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta8 b;

    public /* synthetic */ ra8(ta8 ta8Var, byte b) {
        this.a = b;
        this.b = ta8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ta8 ta8Var = this.b;
        switch (b) {
            case 0:
                ta8Var.s = null;
                break;
            default:
                ta8Var.w = null;
                break;
        }
    }
}
