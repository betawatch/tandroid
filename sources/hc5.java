// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mc5 b;

    public /* synthetic */ hc5(mc5 mc5Var, byte b) {
        this.a = b;
        this.b = mc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mc5 mc5Var = this.b;
        switch (b) {
            case 0:
                mc5Var.b.setVisibility(8);
                mc5Var.F = false;
                mc5Var.G = 0.0f;
                break;
            default:
                mc5Var.e.setVisibility(8);
                break;
        }
    }
}
