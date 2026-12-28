// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class u61 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v61 b;

    public /* synthetic */ u61(v61 v61Var, byte b) {
        this.a = b;
        this.b = v61Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v61 v61Var = this.b;
        switch (b) {
            case 0:
                v61Var.Q = false;
                v61Var.e.t(null, false, true);
                break;
            default:
                v61Var.a0 = 1.0f;
                v61Var.invalidate();
                break;
        }
    }
}
