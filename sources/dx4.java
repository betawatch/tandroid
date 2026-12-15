// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class dx4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx4 b;

    public /* synthetic */ dx4(gx4 gx4Var, byte b) {
        this.a = b;
        this.b = gx4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        gx4 gx4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                gx4Var.b.d = 0.0f;
                gx4Var.e0 = null;
                gx4Var.j(gx4Var.M);
                break;
        }
    }
}
