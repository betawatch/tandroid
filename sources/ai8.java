// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ai8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bi8 b;

    public /* synthetic */ ai8(bi8 bi8Var, byte b) {
        this.a = b;
        this.b = bi8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        bi8 bi8Var = this.b;
        switch (b) {
            case 0:
                bi8Var.a.n.setVisibility(8);
                break;
            default:
                bi8Var.a.h.setVisibility(8);
                break;
        }
    }
}
