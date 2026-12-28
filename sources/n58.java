// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class n58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y58 b;

    public /* synthetic */ n58(y58 y58Var, byte b) {
        this.a = b;
        this.b = y58Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.H1 = 0.0f;
                y58Var.F1.setAlpha(1.0f);
                y58Var.F1.setVisibility(8);
                y58Var.F1.k();
                break;
            case 1:
                y58Var.Z1.setTranslationY(0.0f);
                break;
            default:
                y58Var.c2 = false;
                y58Var.Z1.setTranslationY(0.0f);
                y58Var.n0();
                break;
        }
    }
}
