// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class bc0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oc0 b;

    public /* synthetic */ bc0(oc0 oc0Var, byte b) {
        this.a = b;
        this.b = oc0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oc0 oc0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                oc0Var.f = false;
                break;
            default:
                oc0Var.n0(false, oc0Var.G ? 1.0f : 0.0f);
                oc0Var.G = false;
                break;
        }
    }
}
