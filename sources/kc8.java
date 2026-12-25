// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class kc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bl9 b;

    public /* synthetic */ kc8(bl9 bl9Var, byte b) {
        this.a = b;
        this.b = bl9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bl9 bl9Var = this.b;
        switch (b) {
            case 0:
                cn.F2(bl9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                bl9Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                bl9Var.U = null;
                bl9Var.r0 = 0.0f;
                bl9Var.p0 = null;
                bl9Var.invalidate();
                break;
        }
    }
}
