// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ai4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gi4 b;

    public /* synthetic */ ai4(gi4 gi4Var, byte b) {
        this.a = b;
        this.b = gi4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gi4 gi4Var = this.b;
        switch (b) {
            case 0:
                if (gi4Var.D0 == animator) {
                    gi4Var.D0 = null;
                    break;
                }
                break;
            default:
                gi4Var.W = gi4Var.e0;
                gi4Var.d0 = gi4Var.h0;
                gi4Var.a0 = gi4Var.f0;
                gi4Var.b0 = gi4Var.g0;
                gi4Var.e0 = -1;
                gi4Var.f0 = -1;
                gi4Var.g0 = -1;
                gi4Var.h0 = -1;
                break;
        }
    }
}
