// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class fb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ hb4 a;

    public fb4(hb4 hb4Var) {
        this.a = hb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        hb4 hb4Var = this.a;
        if (hb4Var.r) {
            hb4Var.d.setVisibility(4);
        } else {
            hb4Var.e.setVisibility(4);
        }
    }
}
