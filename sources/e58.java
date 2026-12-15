// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class e58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd9 b;

    public /* synthetic */ e58(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kd9 kd9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(kd9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                kd9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                kd9Var.R = null;
                kd9Var.o0 = 0.0f;
                kd9Var.m0 = null;
                kd9Var.invalidate();
                break;
        }
    }
}
