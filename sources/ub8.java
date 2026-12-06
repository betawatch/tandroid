// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ub8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd8 b;

    public /* synthetic */ ub8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        yb8 yb8Var;
        Runnable runnable;
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                dd8Var.T2 = 0.0f;
                dd8Var.R2.setAlpha(1.0f);
                dd8Var.R2.setVisibility(8);
                dd8Var.R2.k();
                break;
            default:
                super.onAnimationEnd(animator);
                dd8Var.n2.e();
                dd8Var.h2 = dd8Var.O1;
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null && (runnable = wb8Var.x) != null) {
                    runnable.run();
                    wb8Var.x = null;
                }
                if (dd8Var.k1 && !dd8Var.V1) {
                    dkb dkbVar = ((ujb) dd8Var.q1).d;
                    if (dkbVar.y) {
                        dkbVar.y = false;
                        dkbVar.U();
                    }
                }
                if (!dd8Var.V1 && (yb8Var = dd8Var.D2) != null) {
                    yb8Var.setVisibility(8);
                }
                dd8Var.v2 = true;
                dd8Var.invalidate();
                break;
        }
    }
}
