// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class nf8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg8 b;

    public /* synthetic */ nf8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        rf8 rf8Var;
        Runnable runnable;
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                vg8Var.U2 = 0.0f;
                vg8Var.S2.setAlpha(1.0f);
                vg8Var.S2.setVisibility(8);
                vg8Var.S2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                vg8Var.o2.e();
                vg8Var.i2 = vg8Var.P1;
                pf8 pf8Var = vg8Var.C1;
                if (pf8Var != null && (runnable = pf8Var.x) != null) {
                    runnable.run();
                    pf8Var.x = null;
                }
                if (vg8Var.l1 && !vg8Var.W1) {
                    qob qobVar = ((hob) vg8Var.r1).d;
                    if (qobVar.y) {
                        qobVar.y = false;
                        qobVar.U();
                    }
                }
                if (!vg8Var.W1 && (rf8Var = vg8Var.E2) != null) {
                    rf8Var.setVisibility(8);
                }
                vg8Var.w2 = true;
                vg8Var.invalidate();
                break;
        }
    }
}
