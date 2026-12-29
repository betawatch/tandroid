// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class kk5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk5 b;

    public /* synthetic */ kk5(mk5 mk5Var, byte b) {
        this.a = b;
        this.b = mk5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mk5 mk5Var = this.b;
        switch (b) {
            case 0:
                if (mk5Var.f0 == animator) {
                    mk5Var.f0 = null;
                    mk5Var.b();
                    break;
                }
                break;
            default:
                if (mk5Var.e0 == animator) {
                    mk5Var.e0 = null;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 1:
                lk5 lk5Var = this.b.d0;
                if (lk5Var != null) {
                    ((kl8) lk5Var).a.i0.requestLayout();
                    break;
                }
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
