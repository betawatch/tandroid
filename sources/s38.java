// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ i48 c;

    public /* synthetic */ s38(i48 i48Var, boolean z, byte b) {
        this.a = b;
        this.c = i48Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        i48 i48Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = i48Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i48Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = i48Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i48Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        i48 i48Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = i48Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        i48Var.R.setVisibility(4);
                        break;
                    } else {
                        i48Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = i48Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        i48Var.T.setVisibility(4);
                        break;
                    } else {
                        i48Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
