// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class eh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh4 b;

    public /* synthetic */ eh4(kh4 kh4Var, byte b) {
        this.a = b;
        this.b = kh4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kh4 kh4Var = this.b;
        switch (b) {
            case 0:
                if (kh4Var.D0 == animator) {
                    kh4Var.D0 = null;
                    break;
                }
                break;
            default:
                kh4Var.W = kh4Var.e0;
                kh4Var.d0 = kh4Var.h0;
                kh4Var.a0 = kh4Var.f0;
                kh4Var.b0 = kh4Var.g0;
                kh4Var.e0 = -1;
                kh4Var.f0 = -1;
                kh4Var.g0 = -1;
                kh4Var.h0 = -1;
                break;
        }
    }
}
