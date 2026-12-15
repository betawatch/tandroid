// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class uz5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vz5 b;

    public /* synthetic */ uz5(vz5 vz5Var, byte b) {
        this.a = b;
        this.b = vz5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vz5 vz5Var = this.b;
        switch (b) {
            case 0:
                vz5Var.e.T1 = null;
                vz5Var.requestLayout();
                break;
            default:
                vz5Var.e.T1 = null;
                vz5Var.a = false;
                break;
        }
    }
}
