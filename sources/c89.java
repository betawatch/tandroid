// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class c89 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d89 b;

    public /* synthetic */ c89(d89 d89Var, byte b) {
        this.a = b;
        this.b = d89Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        d89 d89Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = d89Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d89Var.s = null;
                    d89Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = d89Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d89Var.s = null;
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
        d89 d89Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d89Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d89Var.h = null;
                }
                xw7.e().k(xw7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = d89Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d89Var.s = null;
                    if (d89Var.x) {
                        d89Var.setLayerType(0, null);
                    }
                }
                xw7.e().k(xw7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = d89Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    d89Var.s = null;
                    bm.g3(new j69(this, b2));
                }
                xw7.e().k(xw7.m1, 512);
                break;
        }
    }
}
