// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class p59 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q59 b;

    public /* synthetic */ p59(q59 q59Var, byte b) {
        this.a = b;
        this.b = q59Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        q59 q59Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = q59Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q59Var.s = null;
                    q59Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = q59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q59Var.s = null;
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
        q59 q59Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = q59Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    q59Var.h = null;
                }
                yv7.e().k(yv7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = q59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    q59Var.s = null;
                    if (q59Var.x) {
                        q59Var.setLayerType(0, null);
                    }
                }
                yv7.e().k(yv7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = q59Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    q59Var.s = null;
                    nm.h3(new qy8(this, (byte) 11));
                }
                yv7.e().k(yv7.m1, 512);
                break;
        }
    }
}
