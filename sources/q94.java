// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q94 extends AnimatorListenerAdapter {
    public final /* synthetic */ s94 a;

    public q94(s94 s94Var) {
        this.a = s94Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        s94 s94Var = this.a;
        if (s94Var.r) {
            s94Var.d.setVisibility(4);
        } else {
            s94Var.e.setVisibility(4);
        }
    }
}
