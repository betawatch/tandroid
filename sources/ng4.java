// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ng4 extends AnimatorListenerAdapter {
    public final /* synthetic */ pg4 a;

    public ng4(pg4 pg4Var) {
        this.a = pg4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        pg4 pg4Var = this.a;
        if (pg4Var.r) {
            pg4Var.d.setVisibility(4);
        } else {
            pg4Var.e.setVisibility(4);
        }
    }
}
