// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class co8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jo8 b;

    public /* synthetic */ co8(jo8 jo8Var, byte b) {
        this.a = b;
        this.b = jo8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jo8 jo8Var = this.b;
        switch (b) {
            case 0:
                jo8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                jo8Var.S.setTranslationY(0.0f);
                break;
            default:
                jo8Var.S.setTranslationY(0.0f);
                jo8Var.n0();
                break;
        }
    }
}
