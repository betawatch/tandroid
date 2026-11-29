// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class m72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d82 b;

    public /* synthetic */ m72(d82 d82Var, byte b) {
        this.a = b;
        this.b = d82Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        d82 d82Var = this.b;
        switch (b) {
            case 0:
                d82Var.F.setTranslationY(0.0f);
                break;
            case 1:
                d82Var.F.setTranslationY(0.0f);
                break;
            default:
                d82Var.g1 = false;
                d82Var.F.setTranslationY(0.0f);
                d82Var.a0();
                break;
        }
    }
}
