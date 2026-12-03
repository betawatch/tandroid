// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
