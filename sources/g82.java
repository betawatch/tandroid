// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class g82 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x82 b;

    public /* synthetic */ g82(x82 x82Var, byte b) {
        this.a = b;
        this.b = x82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        x82 x82Var = this.b;
        switch (b) {
            case 0:
                x82Var.Q.setTranslationY(0.0f);
                break;
            case 1:
                x82Var.Q.setTranslationY(0.0f);
                break;
            default:
                x82Var.r1 = false;
                x82Var.Q.setTranslationY(0.0f);
                x82Var.o0();
                break;
        }
    }
}
