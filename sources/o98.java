// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class o98 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya8 b;

    public /* synthetic */ o98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        s98 s98Var;
        Runnable runnable;
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                ya8Var.j3 = 0.0f;
                ya8Var.h3.setAlpha(1.0f);
                ya8Var.h3.setVisibility(8);
                ya8Var.h3.k();
                break;
            default:
                super.onAnimationEnd(animator);
                ya8Var.D2.e();
                ya8Var.x2 = ya8Var.e2;
                q98 q98Var = ya8Var.R1;
                if (q98Var != null && (runnable = q98Var.x) != null) {
                    runnable.run();
                    q98Var.x = null;
                }
                if (ya8Var.A1 && !ya8Var.l2) {
                    ohb ohbVar = ((fhb) ya8Var.G1).d;
                    if (ohbVar.y) {
                        ohbVar.y = false;
                        ohbVar.U();
                    }
                }
                if (!ya8Var.l2 && (s98Var = ya8Var.T2) != null) {
                    s98Var.setVisibility(8);
                }
                ya8Var.L2 = true;
                ya8Var.invalidate();
                break;
        }
    }
}
