// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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
