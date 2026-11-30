// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class my7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ q69 b;

    public /* synthetic */ my7(q69 q69Var, byte b) {
        this.a = b;
        this.b = q69Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        q69 q69Var = this.b;
        switch (b) {
            case 0:
                gl.C2(q69Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                q69Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                q69Var.R = null;
                q69Var.o0 = 0.0f;
                q69Var.m0 = null;
                q69Var.invalidate();
                break;
        }
    }
}
