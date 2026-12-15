// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class c69 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d69 b;

    public /* synthetic */ c69(d69 d69Var, byte b) {
        this.a = b;
        this.b = d69Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        d69 d69Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = d69Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d69Var.s = null;
                    d69Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = d69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d69Var.s = null;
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
        d69 d69Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = d69Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    d69Var.h = null;
                }
                ov7.e().k(ov7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = d69Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    d69Var.s = null;
                    if (d69Var.x) {
                        d69Var.setLayerType(0, null);
                    }
                }
                ov7.e().k(ov7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = d69Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    d69Var.s = null;
                    bm.f3(new f49(this, (byte) 2));
                }
                ov7.e().k(ov7.m1, 512);
                break;
        }
    }
}
