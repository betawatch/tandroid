// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iu8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ju8 b;

    public /* synthetic */ iu8(ju8 ju8Var, byte b) {
        this.a = b;
        this.b = ju8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ju8 ju8Var = this.b;
        switch (b) {
            case 0:
                ju8Var.a.n.setVisibility(8);
                break;
            default:
                ju8Var.a.h.setVisibility(8);
                break;
        }
    }
}
