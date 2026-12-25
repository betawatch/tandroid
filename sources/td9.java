// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class td9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ud9 b;

    public /* synthetic */ td9(ud9 ud9Var, byte b) {
        this.a = b;
        this.b = ud9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ud9 ud9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = ud9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ud9Var.s = null;
                    ud9Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = ud9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ud9Var.s = null;
                    break;
                }
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ud9 ud9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ud9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ud9Var.h = null;
                }
                v28.e().k(v28.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = ud9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ud9Var.s = null;
                    if (ud9Var.x) {
                        ud9Var.setLayerType(0, null);
                    }
                }
                v28.e().k(v28.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = ud9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    ud9Var.s = null;
                    cn.g3(new s69(this, (byte) 10));
                }
                v28.e().k(v28.m1, 512);
                break;
        }
    }
}
