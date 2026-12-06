// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ r78 c;

    public /* synthetic */ a78(r78 r78Var, boolean z, byte b) {
        this.a = b;
        this.c = r78Var;
        this.b = z;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        r78 r78Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = r78Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    r78Var.N = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = r78Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    r78Var.N = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        boolean z = this.b;
        r78 r78Var = this.c;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = r78Var.N;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    if (!z) {
                        r78Var.O.setVisibility(4);
                        break;
                    } else {
                        r78Var.M.getContentView().setVisibility(4);
                        break;
                    }
                }
                break;
            default:
                AnimatorSet animatorSet2 = r78Var.N;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    if (!z) {
                        r78Var.Q.setVisibility(4);
                        break;
                    } else {
                        r78Var.P.setVisibility(4);
                        break;
                    }
                }
                break;
        }
    }
}
