// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class id5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd5 b;

    public /* synthetic */ id5(kd5 kd5Var, byte b) {
        this.a = b;
        this.b = kd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kd5 kd5Var = this.b;
        switch (b) {
            case 0:
                kd5Var.F = false;
                kd5Var.invalidate();
                break;
            case 1:
                jd5 jd5Var = kd5Var.b0;
                float f = kd5Var.W ? 0.0f : 1.0f;
                kd5Var.a0 = f;
                jd5Var.setAlpha(f);
                jd5Var.setVisibility(kd5Var.W ? 8 : 0);
                kd5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                kd5Var.H0 = null;
                gd5 gd5Var = kd5Var.a;
                gd5Var.setRotationY(0.0f);
                if (!kd5Var.I0) {
                    gd5Var.d.a();
                    break;
                }
                break;
            case 3:
                kd5Var.F = false;
                break;
            default:
                kd5Var.F = false;
                break;
        }
    }
}
