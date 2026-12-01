// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class em8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm8 b;

    public /* synthetic */ em8(lm8 lm8Var, byte b) {
        this.a = b;
        this.b = lm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        lm8 lm8Var = this.b;
        switch (b) {
            case 0:
                lm8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                lm8Var.S.setTranslationY(0.0f);
                break;
            default:
                lm8Var.S.setTranslationY(0.0f);
                lm8Var.m0();
                break;
        }
    }
}
