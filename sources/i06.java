// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class i06 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j06 b;

    public /* synthetic */ i06(j06 j06Var, byte b) {
        this.a = b;
        this.b = j06Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        j06 j06Var = this.b;
        switch (b) {
            case 0:
                j06Var.e.W1 = null;
                j06Var.requestLayout();
                break;
            default:
                j06Var.e.W1 = null;
                j06Var.a = false;
                break;
        }
    }
}
