// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ad9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd9 b;

    public /* synthetic */ ad9(bd9 bd9Var, byte b) {
        this.a = b;
        this.b = bd9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        bd9 bd9Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = bd9Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bd9Var.s = null;
                    bd9Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = bd9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    bd9Var.s = null;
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
        bd9 bd9Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = bd9Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    bd9Var.h = null;
                }
                v18.e().k(v18.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = bd9Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    bd9Var.s = null;
                    if (bd9Var.x) {
                        bd9Var.setLayerType(0, null);
                    }
                }
                v18.e().k(v18.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = bd9Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    bd9Var.s = null;
                    cm.f3(new bb9(this, (byte) 3));
                }
                v18.e().k(v18.m1, 512);
                break;
        }
    }
}
