// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class eh8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ wh8 c;

    public /* synthetic */ eh8(wh8 wh8Var, boolean z, byte b) {
        this.a = b;
        this.c = wh8Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        wh8 wh8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wh8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    wh8Var.Q = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = wh8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    wh8Var.Q = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        wh8 wh8Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = wh8Var.Q;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        wh8Var.R.setVisibility(4);
                        break;
                    } else {
                        wh8Var.P.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = wh8Var.Q;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        wh8Var.T.setVisibility(4);
                        break;
                    } else {
                        wh8Var.S.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
