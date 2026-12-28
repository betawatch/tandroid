// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class l58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vc9 b;

    public /* synthetic */ l58(vc9 vc9Var, byte b) {
        this.a = b;
        this.b = vc9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vc9 vc9Var = this.b;
        switch (b) {
            case 0:
                nm.F2(vc9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                vc9Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                vc9Var.U = null;
                vc9Var.r0 = 0.0f;
                vc9Var.p0 = null;
                vc9Var.invalidate();
                break;
        }
    }
}
