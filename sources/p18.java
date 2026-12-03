// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class p18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b28 b;

    public /* synthetic */ p18(b28 b28Var, byte b) {
        this.a = b;
        this.b = b28Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b28 b28Var = this.b;
        switch (b) {
            case 0:
                b28Var.V1 = 0.0f;
                b28Var.T1.setAlpha(1.0f);
                b28Var.T1.setVisibility(8);
                b28Var.T1.k();
                break;
            case 1:
                b28Var.n2.setTranslationY(0.0f);
                break;
            default:
                b28Var.q2 = false;
                b28Var.n2.setTranslationY(0.0f);
                b28Var.v0();
                break;
        }
    }
}
