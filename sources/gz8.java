// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class gz8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hz8 b;

    public /* synthetic */ gz8(hz8 hz8Var, byte b) {
        this.a = b;
        this.b = hz8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        hz8 hz8Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = hz8Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hz8Var.s = null;
                    hz8Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = hz8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    hz8Var.s = null;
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
        hz8 hz8Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = hz8Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    hz8Var.h = null;
                }
                ep7.e().k(100, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = hz8Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    hz8Var.s = null;
                    if (hz8Var.x) {
                        hz8Var.setLayerType(0, null);
                    }
                }
                ep7.e().k(100, 512);
                break;
            default:
                AnimatorSet animatorSet3 = hz8Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    hz8Var.s = null;
                    gl.d3(new om8(this, (byte) 19));
                }
                ep7.e().k(100, 512);
                break;
        }
    }
}
