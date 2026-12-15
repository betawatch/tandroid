// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
