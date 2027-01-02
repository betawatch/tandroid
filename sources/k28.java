// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class k28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l28 b;

    public /* synthetic */ k28(l28 l28Var, byte b) {
        this.a = b;
        this.b = l28Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        l28 l28Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = (AnimatorSet) l28Var.e;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l28Var.e = null;
                    break;
                }
                break;
            case 1:
                AnimatorSet animatorSet2 = (AnimatorSet) l28Var.e;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l28Var.e = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet3 = (AnimatorSet) l28Var.e;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l28Var.e = null;
                    break;
                }
                break;
        }
    }
}
