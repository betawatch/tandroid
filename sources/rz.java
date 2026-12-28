// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class rz extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v22 b;

    public /* synthetic */ rz(v22 v22Var, byte b) {
        this.a = b;
        this.b = v22Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = v22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    v22Var.y = null;
                    v22Var.H = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = v22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    v22Var.y = null;
                    v22Var.H = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xxa xxaVar;
        byte b = this.a;
        v22 v22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = v22Var.y;
                byte b2 = 1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    v22Var.y = null;
                    v22Var.H = (byte) 0;
                    nm.h3(new qz(this, b2));
                }
                yv7.e().k(yv7.m1, 512);
                break;
            case 1:
                if (v22Var.D3 == animator) {
                    v22Var.D3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = v22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (xxaVar = v22Var.U3) != null && !xxaVar.f) {
                    up1 up1Var = v22Var.W3;
                    v22Var.W3 = null;
                    if (up1Var != null) {
                        up1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
