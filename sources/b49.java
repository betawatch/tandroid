// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class b49 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c49 b;

    public /* synthetic */ b49(c49 c49Var, byte b) {
        this.a = b;
        this.b = c49Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        c49 c49Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = c49Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    c49Var.s = null;
                    c49Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = c49Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c49Var.s = null;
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
        c49 c49Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = c49Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    c49Var.h = null;
                }
                yt7.e().k(yt7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = c49Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    c49Var.s = null;
                    if (c49Var.x) {
                        c49Var.setLayerType(0, null);
                    }
                }
                yt7.e().k(yt7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = c49Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    c49Var.s = null;
                    ul.e3(new dk8(this, (byte) 27));
                }
                yt7.e().k(yt7.m1, 512);
                break;
        }
    }
}
