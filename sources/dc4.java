// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dc4 extends AnimatorListenerAdapter {
    public final /* synthetic */ fc4 a;

    public dc4(fc4 fc4Var) {
        this.a = fc4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        fc4 fc4Var = this.a;
        if (fc4Var.r) {
            fc4Var.d.setVisibility(4);
        } else {
            fc4Var.e.setVisibility(4);
        }
    }
}
