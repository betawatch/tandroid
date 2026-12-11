// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a59 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c59 b;

    public /* synthetic */ a59(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = c59Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    c59Var.s = null;
                    c59Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = c59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c59Var.s = null;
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
        c59 c59Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = c59Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    c59Var.h = null;
                }
                ru7.e().k(ru7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = c59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c59Var.s = null;
                    if (c59Var.x) {
                        c59Var.setLayerType(0, null);
                    }
                }
                ru7.e().k(ru7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = c59Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    c59Var.s = null;
                    am.f3(new b59(this, b2));
                }
                ru7.e().k(ru7.m1, 512);
                break;
        }
    }
}
