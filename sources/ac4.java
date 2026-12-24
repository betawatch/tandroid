// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ac4 extends AnimatorListenerAdapter {
    public final /* synthetic */ cc4 a;

    public ac4(cc4 cc4Var) {
        this.a = cc4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        cc4 cc4Var = this.a;
        if (cc4Var.r) {
            cc4Var.d.setVisibility(4);
        } else {
            cc4Var.e.setVisibility(4);
        }
    }
}
