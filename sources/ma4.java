// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ma4 extends AnimatorListenerAdapter {
    public final /* synthetic */ oa4 a;

    public ma4(oa4 oa4Var) {
        this.a = oa4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        oa4 oa4Var = this.a;
        if (oa4Var.r) {
            oa4Var.d.setVisibility(4);
        } else {
            oa4Var.e.setVisibility(4);
        }
    }
}
