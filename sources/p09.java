// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p09 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q09 b;

    public /* synthetic */ p09(q09 q09Var, byte b) {
        this.a = b;
        this.b = q09Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        q09 q09Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = q09Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q09Var.s = null;
                    q09Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = q09Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q09Var.s = null;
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
        q09 q09Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = q09Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q09Var.h = null;
                }
                lq7.e().k(100, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = q09Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q09Var.s = null;
                    if (q09Var.x) {
                        q09Var.setLayerType(0, null);
                    }
                }
                lq7.e().k(100, 512);
                break;
            default:
                AnimatorSet animatorSet3 = q09Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q09Var.s = null;
                    hl.d3(new hk8(this, (byte) 19));
                }
                lq7.e().k(100, 512);
                break;
        }
    }
}
