// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ z28 c;

    public /* synthetic */ i28(z28 z28Var, boolean z, byte b) {
        this.a = b;
        this.c = z28Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        z28 z28Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = z28Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    z28Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = z28Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    z28Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        z28 z28Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = z28Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        z28Var.O.setVisibility(4);
                        break;
                    } else {
                        z28Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = z28Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        z28Var.Q.setVisibility(4);
                        break;
                    } else {
                        z28Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
