// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class g00 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s42 b;

    public /* synthetic */ g00(s42 s42Var, byte b) {
        this.a = b;
        this.b = s42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    s42Var.y = null;
                    s42Var.H = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = s42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    s42Var.y = null;
                    s42Var.H = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a8b a8bVar;
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = s42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    s42Var.y = null;
                    s42Var.H = (byte) 0;
                    an.h3(new f00(this, (byte) 1));
                }
                q28.e().k(q28.m1, 512);
                break;
            case 1:
                if (s42Var.D3 == animator) {
                    s42Var.D3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = s42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (a8bVar = s42Var.U3) != null && !a8bVar.f) {
                    cr1 cr1Var = s42Var.W3;
                    s42Var.W3 = null;
                    if (cr1Var != null) {
                        cr1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
