// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class um8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bn8 b;

    public /* synthetic */ um8(bn8 bn8Var, byte b) {
        this.a = b;
        this.b = bn8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bn8 bn8Var = this.b;
        switch (b) {
            case 0:
                bn8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                bn8Var.S.setTranslationY(0.0f);
                break;
            default:
                bn8Var.S.setTranslationY(0.0f);
                bn8Var.n0();
                break;
        }
    }
}
