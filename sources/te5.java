// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class te5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uf5 b;

    public /* synthetic */ te5(uf5 uf5Var, byte b) {
        this.a = b;
        this.b = uf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        uf5 uf5Var = this.b;
        switch (b) {
            case 0:
                uf5Var.K1.setVisibility(4);
                uf5Var.L1.setVisibility(4);
                uf5Var.J1.setVisibility(4);
                break;
            default:
                uf5Var.W1 = null;
                break;
        }
    }
}
