// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class la4 extends AnimatorListenerAdapter {
    public final /* synthetic */ na4 a;

    public la4(na4 na4Var) {
        this.a = na4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        na4 na4Var = this.a;
        if (na4Var.r) {
            na4Var.d.setVisibility(4);
        } else {
            na4Var.e.setVisibility(4);
        }
    }
}
