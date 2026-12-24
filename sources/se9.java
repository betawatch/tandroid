// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class se9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ te9 b;

    public /* synthetic */ se9(te9 te9Var, byte b) {
        this.a = b;
        this.b = te9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        te9 te9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = te9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    te9Var.s = null;
                    te9Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = te9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    te9Var.s = null;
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
        te9 te9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = te9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    te9Var.h = null;
                }
                j38.e().k(j38.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = te9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    te9Var.s = null;
                    if (te9Var.x) {
                        te9Var.setLayerType(0, null);
                    }
                }
                j38.e().k(j38.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = te9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    te9Var.s = null;
                    cn.g3(new h99(this, (byte) 8));
                }
                j38.e().k(j38.m1, 512);
                break;
        }
    }
}
