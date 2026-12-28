// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rm8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sm8 b;

    public /* synthetic */ rm8(sm8 sm8Var, byte b) {
        this.a = b;
        this.b = sm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sm8 sm8Var = this.b;
        switch (b) {
            case 0:
                sm8Var.h = false;
                sm8Var.a = sm8Var.c;
                sm8Var.invalidate();
                int i = sm8Var.N;
                if (i >= 0) {
                    sm8Var.b(i);
                    sm8Var.N = -1;
                    break;
                }
                break;
            default:
                sm8Var.n = false;
                sm8Var.h = false;
                sm8Var.invalidate();
                int i2 = sm8Var.N;
                if (i2 >= 0) {
                    sm8Var.b(i2);
                    sm8Var.N = -1;
                }
                sm8Var.a();
                break;
        }
    }
}
