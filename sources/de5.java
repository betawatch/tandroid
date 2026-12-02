// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class de5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fe5 b;

    public /* synthetic */ de5(fe5 fe5Var, byte b) {
        this.a = b;
        this.b = fe5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fe5 fe5Var = this.b;
        switch (b) {
            case 0:
                fe5Var.F = false;
                fe5Var.invalidate();
                break;
            case 1:
                ee5 ee5Var = fe5Var.b0;
                float f = fe5Var.W ? 0.0f : 1.0f;
                fe5Var.a0 = f;
                ee5Var.setAlpha(f);
                ee5Var.setVisibility(fe5Var.W ? 8 : 0);
                fe5Var.a.invalidate();
                break;
            case 2:
                super.onAnimationEnd(animator);
                fe5Var.H0 = null;
                be5 be5Var = fe5Var.a;
                be5Var.setRotationY(0.0f);
                if (!fe5Var.I0) {
                    be5Var.d.a();
                    break;
                }
                break;
            case 3:
                fe5Var.F = false;
                break;
            default:
                fe5Var.F = false;
                break;
        }
    }
}
