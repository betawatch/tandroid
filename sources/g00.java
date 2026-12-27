// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g00 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t42 b;

    public /* synthetic */ g00(t42 t42Var, byte b) {
        this.a = b;
        this.b = t42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = t42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t42Var.y = null;
                    t42Var.H = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = t42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    t42Var.y = null;
                    t42Var.H = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        z8b z8bVar;
        byte b = this.a;
        t42 t42Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = t42Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    t42Var.y = null;
                    t42Var.H = (byte) 0;
                    an.h3(new f00(this, (byte) 1));
                }
                e38.e().k(e38.m1, 512);
                break;
            case 1:
                if (t42Var.D3 == animator) {
                    t42Var.D3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = t42Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (z8bVar = t42Var.U3) != null && !z8bVar.f) {
                    dr1 dr1Var = t42Var.W3;
                    t42Var.W3 = null;
                    if (dr1Var != null) {
                        dr1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
