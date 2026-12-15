// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class bz extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;

    public /* synthetic */ bz(b32 b32Var, byte b) {
        this.a = b;
        this.b = b32Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = b32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        nza nzaVar;
        byte b = this.a;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = b32Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    b32Var.y = null;
                    b32Var.E = (byte) 0;
                    bm.f3(new c1(this, (byte) 29));
                }
                sv7.e().k(sv7.m1, 512);
                break;
            case 1:
                if (b32Var.A3 == animator) {
                    b32Var.A3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = b32Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (nzaVar = b32Var.R3) != null && !nzaVar.f) {
                    ip1 ip1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (ip1Var != null) {
                        ip1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
