// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fa6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ga6 b;
    public final /* synthetic */ ha6 c;

    public /* synthetic */ fa6(ha6 ha6Var, ga6 ga6Var, byte b) {
        this.a = b;
        this.c = ha6Var;
        this.b = ga6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ha6 ha6Var = this.c;
        ga6 ga6Var = this.b;
        switch (b) {
            case 0:
                ga6Var.f = null;
                ha6Var.a();
                break;
            default:
                ga6Var.f = null;
                ha6Var.a();
                break;
        }
    }
}
