// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class qi8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ri8 b;

    public /* synthetic */ qi8(ri8 ri8Var, byte b) {
        this.a = b;
        this.b = ri8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ri8 ri8Var = this.b;
        switch (b) {
            case 0:
                ri8Var.a.n.setVisibility(8);
                break;
            default:
                ri8Var.a.h.setVisibility(8);
                break;
        }
    }
}
