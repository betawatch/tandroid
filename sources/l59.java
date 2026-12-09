// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l59 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m59 b;

    public /* synthetic */ l59(m59 m59Var, byte b) {
        this.a = b;
        this.b = m59Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        m59 m59Var = this.b;
        switch (b) {
            case 1:
                AnimatorSet animatorSet = m59Var.s;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m59Var.s = null;
                    m59Var.getClass();
                    break;
                }
                break;
            case 2:
                AnimatorSet animatorSet2 = m59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m59Var.s = null;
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
        m59 m59Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = m59Var.h;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    m59Var.h = null;
                }
                dv7.e().k(dv7.m1, 512);
                break;
            case 1:
                AnimatorSet animatorSet2 = m59Var.s;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    m59Var.s = null;
                    if (m59Var.x) {
                        m59Var.setLayerType(0, null);
                    }
                }
                dv7.e().k(dv7.m1, 512);
                break;
            default:
                AnimatorSet animatorSet3 = m59Var.s;
                if (animatorSet3 != null && animatorSet3.equals(animator)) {
                    m59Var.s = null;
                    bm.f3(new o39(this, (byte) 2));
                }
                dv7.e().k(dv7.m1, 512);
                break;
        }
    }
}
