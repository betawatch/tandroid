// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class gb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ ib4 a;

    public gb4(ib4 ib4Var) {
        this.a = ib4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ib4 ib4Var = this.a;
        if (ib4Var.r) {
            ib4Var.d.setVisibility(4);
        } else {
            ib4Var.e.setVisibility(4);
        }
    }
}
