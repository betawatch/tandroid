// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cq4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gq4 b;

    public /* synthetic */ cq4(gq4 gq4Var, byte b) {
        this.a = b;
        this.b = gq4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                rv7.f(dlc.t0).d(new kl4(this, (byte) 7));
                break;
            default:
                rv7.f(dlc.t0).d(new kl4(this, (byte) 8));
                break;
        }
    }
}
