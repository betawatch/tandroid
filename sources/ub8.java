// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ub8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hk9 b;

    public /* synthetic */ ub8(hk9 hk9Var, byte b) {
        this.a = b;
        this.b = hk9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hk9 hk9Var = this.b;
        switch (b) {
            case 0:
                cm.E2(hk9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                hk9Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                hk9Var.U = null;
                hk9Var.r0 = 0.0f;
                hk9Var.p0 = null;
                hk9Var.invalidate();
                break;
        }
    }
}
