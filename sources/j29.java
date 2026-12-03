// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j29 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k29 b;

    public /* synthetic */ j29(k29 k29Var, byte b) {
        this.a = b;
        this.b = k29Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        k29 k29Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = k29Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    k29Var.s = null;
                    k29Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = k29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    k29Var.s = null;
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
        k29 k29Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = k29Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    k29Var.h = null;
                }
                ds7.e().k(100, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = k29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    k29Var.s = null;
                    if (k29Var.x) {
                        k29Var.setLayerType(0, null);
                    }
                }
                ds7.e().k(100, 512);
                break;
            default:
                AnimatorSet animatorSet3 = k29Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    k29Var.s = null;
                    ol.d3(new qj8(this, (byte) 22));
                }
                ds7.e().k(100, 512);
                break;
        }
    }
}
