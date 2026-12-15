// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class a58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gd9 b;

    public /* synthetic */ a58(gd9 gd9Var, byte b) {
        this.a = b;
        this.b = gd9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gd9 gd9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(gd9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                gd9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                gd9Var.R = null;
                gd9Var.o0 = 0.0f;
                gd9Var.m0 = null;
                gd9Var.invalidate();
                break;
        }
    }
}
