// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ib6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rb6 b;

    public /* synthetic */ ib6(rb6 rb6Var, byte b) {
        this.a = b;
        this.b = rb6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rb6 rb6Var = this.b;
        switch (b) {
            case 0:
                rb6Var.O1.setTranslationY(0.0f);
                break;
            default:
                rb6Var.R1 = false;
                rb6Var.O1.setTranslationY(0.0f);
                rb6Var.e0();
                break;
        }
    }
}
