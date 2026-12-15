// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class f58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r58 b;

    public /* synthetic */ f58(r58 r58Var, byte b) {
        this.a = b;
        this.b = r58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        r58 r58Var = this.b;
        switch (b) {
            case 0:
                r58Var.C1 = 0.0f;
                r58Var.A1.setAlpha(1.0f);
                r58Var.A1.setVisibility(8);
                r58Var.A1.k();
                break;
            case 1:
                r58Var.U1.setTranslationY(0.0f);
                break;
            default:
                r58Var.X1 = false;
                r58Var.U1.setTranslationY(0.0f);
                r58Var.n0();
                break;
        }
    }
}
