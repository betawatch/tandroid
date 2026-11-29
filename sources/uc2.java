// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd2 b;

    public /* synthetic */ uc2(bd2 bd2Var, byte b) {
        this.a = b;
        this.b = bd2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bd2 bd2Var = this.b;
        switch (b) {
            case 0:
                bd2Var.Q5.O0 = true;
                bd2Var.invalidate();
                break;
            default:
                bd2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
