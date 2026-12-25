// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ba2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ta2 b;

    public /* synthetic */ ba2(ta2 ta2Var, byte b) {
        this.a = b;
        this.b = ta2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ta2Var.T.setTranslationY(0.0f);
                break;
            case 1:
                ta2Var.T.setTranslationY(0.0f);
                break;
            default:
                ta2Var.u1 = false;
                ta2Var.T.setTranslationY(0.0f);
                ta2Var.o0();
                break;
        }
    }
}
