// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b58 b;

    public /* synthetic */ a58(b58 b58Var, byte b) {
        this.a = b;
        this.b = b58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b58 b58Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) b58Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b58Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) b58Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b58Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) b58Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    b58Var.e = null;
                    break;
                }
                break;
        }
    }
}
