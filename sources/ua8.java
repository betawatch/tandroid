// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class ua8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb8 b;

    public /* synthetic */ ua8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        xa8 xa8Var;
        Runnable runnable;
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                xb8Var.X2 = 0.0f;
                xb8Var.V2.setAlpha(1.0f);
                xb8Var.V2.setVisibility(8);
                xb8Var.V2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                xb8Var.r2.e();
                xb8Var.l2 = xb8Var.S1;
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null && (runnable = wa8Var.x) != null) {
                    runnable.run();
                    wa8Var.x = null;
                }
                if (xb8Var.o1 && !xb8Var.Z1) {
                    efb efbVar = ((web) xb8Var.u1).d;
                    if (efbVar.y) {
                        efbVar.y = false;
                        efbVar.U();
                    }
                }
                if (!xb8Var.Z1 && (xa8Var = xb8Var.H2) != null) {
                    xa8Var.setVisibility(8);
                }
                xb8Var.z2 = true;
                xb8Var.invalidate();
                break;
        }
    }
}
