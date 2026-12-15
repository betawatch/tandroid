// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class d58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd9 b;

    public /* synthetic */ d58(jd9 jd9Var, byte b) {
        this.a = b;
        this.b = jd9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jd9 jd9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(jd9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                jd9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                jd9Var.R = null;
                jd9Var.o0 = 0.0f;
                jd9Var.m0 = null;
                jd9Var.invalidate();
                break;
        }
    }
}
