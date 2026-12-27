// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vl9 b;

    public /* synthetic */ fd8(vl9 vl9Var, byte b) {
        this.a = b;
        this.b = vl9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vl9 vl9Var = this.b;
        switch (b) {
            case 0:
                an.F2(vl9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                vl9Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                vl9Var.U = null;
                vl9Var.r0 = 0.0f;
                vl9Var.p0 = null;
                vl9Var.invalidate();
                break;
        }
    }
}
