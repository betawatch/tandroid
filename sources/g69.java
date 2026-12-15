// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class g69 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h69 b;

    public /* synthetic */ g69(h69 h69Var, byte b) {
        this.a = b;
        this.b = h69Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        h69 h69Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = h69Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h69Var.s = null;
                    h69Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = h69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    h69Var.s = null;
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
        h69 h69Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = h69Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h69Var.h = null;
                }
                sv7.e().k(sv7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = h69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    h69Var.s = null;
                    if (h69Var.x) {
                        h69Var.setLayerType(0, null);
                    }
                }
                sv7.e().k(sv7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = h69Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    h69Var.s = null;
                    bm.f3(new j49(this, (byte) 2));
                }
                sv7.e().k(sv7.m1, 512);
                break;
        }
    }
}
