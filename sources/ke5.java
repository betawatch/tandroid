// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ke5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd5 b;
    public final /* synthetic */ me5 c;

    public /* synthetic */ ke5(me5 me5Var, kd5 kd5Var, byte b) {
        this.a = b;
        this.c = me5Var;
        this.b = kd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        me5 me5Var = this.c;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                me5Var.O0 = null;
                kd5Var.F = false;
                kd5 kd5Var2 = me5Var.F;
                if (kd5Var2 != null) {
                    if (kd5Var2.getParent() != null) {
                        me5Var.removeView(me5Var.F);
                        me5Var.F.e();
                    }
                    me5Var.F = null;
                    break;
                }
                break;
            case 1:
                me5Var.y.e();
                me5Var.r = null;
                kd5Var.r = false;
                if (!me5Var.b) {
                    me5Var.d();
                    me5Var.E = null;
                    me5Var.d = 0L;
                }
                me5Var.c = me5Var.b ? 1.0f : 0.0f;
                me5Var.j();
                me5Var.g(false);
                if (!me5Var.b) {
                    me5Var.l0.setVisibility(8);
                    me5Var.m0.setVisibility(8);
                    me5Var.f0.setVisibility(8);
                    me5Var.g0.setVisibility(8);
                    break;
                }
                break;
            case 2:
                if (kd5Var.getParent() != null) {
                    me5Var.removeView(kd5Var);
                    kd5Var.e();
                    break;
                }
                break;
            default:
                if (kd5Var.getParent() != null) {
                    me5Var.removeView(kd5Var);
                    kd5Var.e();
                    break;
                }
                break;
        }
    }
}
