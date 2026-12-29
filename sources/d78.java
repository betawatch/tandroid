// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class d78 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ne9 b;

    public /* synthetic */ d78(ne9 ne9Var, byte b) {
        this.a = b;
        this.b = ne9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ne9 ne9Var = this.b;
        switch (b) {
            case 0:
                nm.F2(ne9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                ne9Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                ne9Var.U = null;
                ne9Var.r0 = 0.0f;
                ne9Var.p0 = null;
                ne9Var.invalidate();
                break;
        }
    }
}
