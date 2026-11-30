// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class e28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f28 b;

    public /* synthetic */ e28(f28 f28Var, byte b) {
        this.a = b;
        this.b = f28Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        f28 f28Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) f28Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    f28Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) f28Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    f28Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) f28Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    f28Var.e = null;
                    break;
                }
                break;
        }
    }
}
