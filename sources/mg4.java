// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class mg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ og4 a;

    public mg4(og4 og4Var) {
        this.a = og4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        og4 og4Var = this.a;
        if (og4Var.r) {
            og4Var.d.setVisibility(4);
        } else {
            og4Var.e.setVisibility(4);
        }
    }
}
