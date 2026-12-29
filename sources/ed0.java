// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ed0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qd0 b;

    public /* synthetic */ ed0(qd0 qd0Var, byte b) {
        this.a = b;
        this.b = qd0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qd0 qd0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                qd0Var.f = false;
                break;
            default:
                qd0Var.x0(false, qd0Var.J ? 1.0f : 0.0f);
                qd0Var.J = false;
                break;
        }
    }
}
