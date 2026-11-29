// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ia4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ka4 a;

    public ia4(ka4 ka4Var) {
        this.a = ka4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ka4 ka4Var = this.a;
        if (ka4Var.r) {
            ka4Var.d.setVisibility(4);
        } else {
            ka4Var.e.setVisibility(4);
        }
    }
}
