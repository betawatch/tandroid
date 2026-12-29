// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class h79 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i79 b;

    public /* synthetic */ h79(i79 i79Var, byte b) {
        this.a = b;
        this.b = i79Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        i79 i79Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = i79Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i79Var.s = null;
                    i79Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = i79Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i79Var.s = null;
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
        i79 i79Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = i79Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i79Var.h = null;
                }
                ex7.e().k(ex7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = i79Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i79Var.s = null;
                    if (i79Var.x) {
                        i79Var.setLayerType(0, null);
                    }
                }
                ex7.e().k(ex7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = i79Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    i79Var.s = null;
                    nm.h3(new gz8(this, (byte) 13));
                }
                ex7.e().k(ex7.m1, 512);
                break;
        }
    }
}
