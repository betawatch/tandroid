// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rz extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w22 b;

    public /* synthetic */ rz(w22 w22Var, byte b) {
        this.a = b;
        this.b = w22Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w22Var.y;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w22Var.y = null;
                    w22Var.H = (byte) 0;
                    break;
                }
                break;
            case 1:
            default:
                super.onAnimationCancel(animator);
                break;
            case 2:
                AnimatorSet animatorSet2 = w22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    w22Var.y = null;
                    w22Var.H = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        sza szaVar;
        byte b = this.a;
        w22 w22Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = w22Var.y;
                byte b2 = 1;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    w22Var.y = null;
                    w22Var.H = (byte) 0;
                    nm.h3(new qz(this, b2));
                }
                ex7.e().k(ex7.m1, 512);
                break;
            case 1:
                if (w22Var.D3 == animator) {
                    w22Var.D3 = null;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = w22Var.y;
                if (animatorSet2 != null && animatorSet2.equals(animator) && (szaVar = w22Var.U3) != null && !szaVar.f) {
                    ip1 ip1Var = w22Var.W3;
                    w22Var.W3 = null;
                    if (ip1Var != null) {
                        ip1Var.run();
                        break;
                    }
                }
                break;
        }
    }
}
