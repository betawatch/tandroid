// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ak4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gk4 b;

    public /* synthetic */ ak4(gk4 gk4Var, byte b) {
        this.a = b;
        this.b = gk4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gk4 gk4Var = this.b;
        switch (b) {
            case 0:
                if (gk4Var.D0 == animator) {
                    gk4Var.D0 = null;
                    break;
                }
                break;
            default:
                gk4Var.W = gk4Var.e0;
                gk4Var.d0 = gk4Var.h0;
                gk4Var.a0 = gk4Var.f0;
                gk4Var.b0 = gk4Var.g0;
                gk4Var.e0 = -1;
                gk4Var.f0 = -1;
                gk4Var.g0 = -1;
                gk4Var.h0 = -1;
                break;
        }
    }
}
