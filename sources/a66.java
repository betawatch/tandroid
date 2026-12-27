// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class a66 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b66 b;

    public /* synthetic */ a66(b66 b66Var, byte b) {
        this.a = b;
        this.b = b66Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b66 b66Var = this.b;
        switch (b) {
            case 0:
                b66Var.e.W1 = null;
                b66Var.requestLayout();
                break;
            default:
                b66Var.e.W1 = null;
                b66Var.a = false;
                break;
        }
    }
}
