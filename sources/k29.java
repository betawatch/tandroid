// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class k29 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l29 b;

    public /* synthetic */ k29(l29 l29Var, byte b) {
        this.a = b;
        this.b = l29Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        l29 l29Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = l29Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l29Var.s = null;
                    l29Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = l29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l29Var.s = null;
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
        l29 l29Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = l29Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    l29Var.h = null;
                }
                es7.e().k(100, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = l29Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    l29Var.s = null;
                    if (l29Var.x) {
                        l29Var.setLayerType(0, null);
                    }
                }
                es7.e().k(100, 512);
                break;
            default:
                AnimatorSet animatorSet3 = l29Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    l29Var.s = null;
                    ol.d3(new rj8(this, (byte) 22));
                }
                es7.e().k(100, 512);
                break;
        }
    }
}
