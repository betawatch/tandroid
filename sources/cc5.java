// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec5 b;

    public /* synthetic */ cc5(ec5 ec5Var, byte b) {
        this.a = b;
        this.b = ec5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ec5 ec5Var = this.b;
        switch (b) {
            case 0:
                ec5Var.F = false;
                ec5Var.invalidate();
                break;
            case 1:
                dc5 dc5Var = ec5Var.b0;
                float f = ec5Var.W ? 0.0f : 1.0f;
                ec5Var.a0 = f;
                dc5Var.setAlpha(f);
                dc5Var.setVisibility(ec5Var.W ? 8 : 0);
                ec5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                ec5Var.H0 = null;
                ac5 ac5Var = ec5Var.a;
                ac5Var.setRotationY(0.0f);
                if (!ec5Var.I0) {
                    ac5Var.d.a();
                    break;
                }
                break;
            case 3:
                ec5Var.F = false;
                break;
            default:
                ec5Var.F = false;
                break;
        }
    }
}
