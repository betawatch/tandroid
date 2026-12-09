// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class nb4 extends AnimatorListenerAdapter {
    public final /* synthetic */ pb4 a;

    public nb4(pb4 pb4Var) {
        this.a = pb4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        pb4 pb4Var = this.a;
        if (pb4Var.r) {
            pb4Var.d.setVisibility(4);
        } else {
            pb4Var.e.setVisibility(4);
        }
    }
}
