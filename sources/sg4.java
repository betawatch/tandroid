// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class sg4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ug4 a;

    public sg4(ug4 ug4Var) {
        this.a = ug4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ug4 ug4Var = this.a;
        if (ug4Var.r) {
            ug4Var.d.setVisibility(4);
        } else {
            ug4Var.e.setVisibility(4);
        }
    }
}
