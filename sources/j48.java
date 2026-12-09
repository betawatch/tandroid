// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class j48 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nc9 b;

    public /* synthetic */ j48(nc9 nc9Var, byte b) {
        this.a = b;
        this.b = nc9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nc9 nc9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(nc9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                nc9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                nc9Var.R = null;
                nc9Var.o0 = 0.0f;
                nc9Var.m0 = null;
                nc9Var.invalidate();
                break;
        }
    }
}
