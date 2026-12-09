// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class l48 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y48 b;

    public /* synthetic */ l48(y48 y48Var, byte b) {
        this.a = b;
        this.b = y48Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        y48 y48Var = this.b;
        switch (b) {
            case 0:
                y48Var.B1 = 0.0f;
                y48Var.z1.setAlpha(1.0f);
                y48Var.z1.setVisibility(8);
                y48Var.z1.k();
                break;
            case 1:
                y48Var.T1.setTranslationY(0.0f);
                break;
            default:
                y48Var.W1 = false;
                y48Var.T1.setTranslationY(0.0f);
                y48Var.n0();
                break;
        }
    }
}
