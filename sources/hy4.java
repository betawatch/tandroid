// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hy4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky4 b;

    public /* synthetic */ hy4(ky4 ky4Var, byte b) {
        this.a = b;
        this.b = ky4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ky4 ky4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                break;
            case 2:
                super.onAnimationEnd(animator);
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                break;
            default:
                super.onAnimationEnd(animator);
                ky4Var.b.d = 0.0f;
                ky4Var.h0 = null;
                ky4Var.j(ky4Var.P);
                break;
        }
    }
}
