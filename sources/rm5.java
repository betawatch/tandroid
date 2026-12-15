// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class rm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vm5 b;

    public /* synthetic */ rm5(vm5 vm5Var, byte b) {
        this.a = b;
        this.b = vm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vm5 vm5Var = this.b;
        switch (b) {
            case 0:
                vm5Var.d = null;
                wb5 wb5Var = new wb5(this, (byte) 13);
                vm5Var.e = wb5Var;
                bm.g3(wb5Var, vm5Var.w);
                break;
            default:
                vm5Var.setVisibility(4);
                vm5Var.c = null;
                vm5Var.d = null;
                break;
        }
    }
}
