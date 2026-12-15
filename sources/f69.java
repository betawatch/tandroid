// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f69 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g69 b;

    public /* synthetic */ f69(g69 g69Var, byte b) {
        this.a = b;
        this.b = g69Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        g69 g69Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = g69Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g69Var.s = null;
                    g69Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = g69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    g69Var.s = null;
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
        g69 g69Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = g69Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    g69Var.h = null;
                }
                rv7.e().k(rv7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = g69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    g69Var.s = null;
                    if (g69Var.x) {
                        g69Var.setLayerType(0, null);
                    }
                }
                rv7.e().k(rv7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = g69Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    g69Var.s = null;
                    bm.f3(new i49(this, (byte) 2));
                }
                rv7.e().k(rv7.m1, 512);
                break;
        }
    }
}
