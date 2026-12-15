// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class rg5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tg5 b;

    public /* synthetic */ rg5(tg5 tg5Var, byte b) {
        this.a = b;
        this.b = tg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tg5 tg5Var = this.b;
        switch (b) {
            case 0:
                tg5Var.F = false;
                tg5Var.invalidate();
                break;
            case 1:
                sg5 sg5Var = tg5Var.b0;
                float f = tg5Var.W ? 0.0f : 1.0f;
                tg5Var.a0 = f;
                sg5Var.setAlpha(f);
                sg5Var.setVisibility(tg5Var.W ? 8 : 0);
                tg5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                tg5Var.H0 = null;
                pg5 pg5Var = tg5Var.a;
                pg5Var.setRotationY(0.0f);
                if (!tg5Var.I0) {
                    pg5Var.d.a();
                    break;
                }
                break;
            case 3:
                tg5Var.F = false;
                break;
            default:
                tg5Var.F = false;
                break;
        }
    }
}
