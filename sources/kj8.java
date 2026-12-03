// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kj8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lj8 b;

    public /* synthetic */ kj8(lj8 lj8Var, byte b) {
        this.a = b;
        this.b = lj8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lj8 lj8Var = this.b;
        switch (b) {
            case 0:
                lj8Var.h = false;
                lj8Var.a = lj8Var.c;
                lj8Var.invalidate();
                int i = lj8Var.K;
                if (i >= 0) {
                    lj8Var.b(i);
                    lj8Var.K = -1;
                    break;
                }
                break;
            default:
                lj8Var.n = false;
                lj8Var.h = false;
                lj8Var.invalidate();
                int i2 = lj8Var.K;
                if (i2 >= 0) {
                    lj8Var.b(i2);
                    lj8Var.K = -1;
                }
                lj8Var.a();
                break;
        }
    }
}
