// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class le5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ me5 b;

    public /* synthetic */ le5(me5 me5Var, byte b) {
        this.a = b;
        this.b = me5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        me5 me5Var = this.b;
        switch (b) {
            case 0:
                me5Var.O0 = null;
                me5Var.E.F = false;
                kd5 kd5Var = me5Var.F;
                if (kd5Var != null) {
                    if (kd5Var.getParent() != null) {
                        me5Var.removeView(me5Var.F);
                        me5Var.F.e();
                    }
                    me5Var.F = null;
                    break;
                }
                break;
            case 1:
                super.onAnimationEnd(animator);
                me5Var.K0 = null;
                me5Var.J0 = 0.0f;
                me5Var.invalidate();
                break;
            default:
                me5Var.C0 = null;
                me5Var.z0 = 1.0f;
                me5Var.s0 = 0.0f;
                me5Var.t0 = 0.0f;
                me5Var.invalidate();
                break;
        }
    }
}
