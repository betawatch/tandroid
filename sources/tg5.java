// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg5 b;

    public /* synthetic */ tg5(vg5 vg5Var, byte b) {
        this.a = b;
        this.b = vg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vg5 vg5Var = this.b;
        switch (b) {
            case 0:
                vg5Var.F = false;
                vg5Var.invalidate();
                break;
            case 1:
                ug5 ug5Var = vg5Var.b0;
                float f = vg5Var.W ? 0.0f : 1.0f;
                vg5Var.a0 = f;
                ug5Var.setAlpha(f);
                ug5Var.setVisibility(vg5Var.W ? 8 : 0);
                vg5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                vg5Var.H0 = null;
                rg5 rg5Var = vg5Var.a;
                rg5Var.setRotationY(0.0f);
                if (!vg5Var.I0) {
                    rg5Var.d.a();
                    break;
                }
                break;
            case 3:
                vg5Var.F = false;
                break;
            default:
                vg5Var.F = false;
                break;
        }
    }
}
