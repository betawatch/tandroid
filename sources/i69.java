// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class i69 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j69 b;

    public /* synthetic */ i69(j69 j69Var, byte b) {
        this.a = b;
        this.b = j69Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        j69 j69Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = j69Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j69Var.s = null;
                    j69Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = j69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j69Var.s = null;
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
        j69 j69Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = j69Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    j69Var.h = null;
                }
                uv7.e().k(uv7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = j69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    j69Var.s = null;
                    if (j69Var.x) {
                        j69Var.setLayerType(0, null);
                    }
                }
                uv7.e().k(uv7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = j69Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    j69Var.s = null;
                    bm.f3(new j49(this, (byte) 3));
                }
                uv7.e().k(uv7.m1, 512);
                break;
        }
    }
}
