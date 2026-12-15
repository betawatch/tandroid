// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cc4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ec4 a;

    public cc4(ec4 ec4Var) {
        this.a = ec4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ec4 ec4Var = this.a;
        if (ec4Var.r) {
            ec4Var.d.setVisibility(4);
        } else {
            ec4Var.e.setVisibility(4);
        }
    }
}
