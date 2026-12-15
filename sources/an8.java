// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class an8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn8 b;

    public /* synthetic */ an8(bn8 bn8Var, byte b) {
        this.a = b;
        this.b = bn8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn8 bn8Var = this.b;
        switch (b) {
            case 0:
                bn8Var.h = false;
                bn8Var.a = bn8Var.c;
                bn8Var.invalidate();
                int i = bn8Var.K;
                if (i >= 0) {
                    bn8Var.b(i);
                    bn8Var.K = -1;
                    break;
                }
                break;
            default:
                bn8Var.n = false;
                bn8Var.h = false;
                bn8Var.invalidate();
                int i2 = bn8Var.K;
                if (i2 >= 0) {
                    bn8Var.b(i2);
                    bn8Var.K = -1;
                }
                bn8Var.a();
                break;
        }
    }
}
