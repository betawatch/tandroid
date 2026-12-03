// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ti4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zi4 b;

    public /* synthetic */ ti4(zi4 zi4Var, byte b) {
        this.a = b;
        this.b = zi4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zi4 zi4Var = this.b;
        switch (b) {
            case 0:
                if (zi4Var.D0 == animator) {
                    zi4Var.D0 = null;
                    break;
                }
                break;
            default:
                zi4Var.W = zi4Var.e0;
                zi4Var.d0 = zi4Var.h0;
                zi4Var.a0 = zi4Var.f0;
                zi4Var.b0 = zi4Var.g0;
                zi4Var.e0 = -1;
                zi4Var.f0 = -1;
                zi4Var.g0 = -1;
                zi4Var.h0 = -1;
                break;
        }
    }
}
