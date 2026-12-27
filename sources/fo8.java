// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fo8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io8 b;

    public /* synthetic */ fo8(io8 io8Var, byte b) {
        this.a = b;
        this.b = io8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        io8 io8Var = this.b;
        switch (b) {
            case 0:
                io8Var.v1 = null;
                break;
            default:
                io8Var.w1 = null;
                break;
        }
    }
}
