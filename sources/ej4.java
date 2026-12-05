// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ej4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj4 b;

    public /* synthetic */ ej4(kj4 kj4Var, byte b) {
        this.a = b;
        this.b = kj4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kj4 kj4Var = this.b;
        switch (b) {
            case 0:
                if (kj4Var.D0 == animator) {
                    kj4Var.D0 = null;
                    break;
                }
                break;
            default:
                kj4Var.W = kj4Var.e0;
                kj4Var.d0 = kj4Var.h0;
                kj4Var.a0 = kj4Var.f0;
                kj4Var.b0 = kj4Var.g0;
                kj4Var.e0 = -1;
                kj4Var.f0 = -1;
                kj4Var.g0 = -1;
                kj4Var.h0 = -1;
                break;
        }
    }
}
