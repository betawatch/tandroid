// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class j26 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s26 b;

    public /* synthetic */ j26(s26 s26Var, byte b) {
        this.a = b;
        this.b = s26Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s26 s26Var = this.b;
        switch (b) {
            case 0:
                s26Var.d2.setTranslationY(0.0f);
                break;
            default:
                s26Var.g2 = false;
                s26Var.d2.setTranslationY(0.0f);
                s26Var.l0();
                break;
        }
    }
}
