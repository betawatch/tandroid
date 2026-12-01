// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lw5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mw5 b;

    public /* synthetic */ lw5(mw5 mw5Var, byte b) {
        this.a = b;
        this.b = mw5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mw5 mw5Var = this.b;
        switch (b) {
            case 0:
                mw5Var.e.T1 = null;
                mw5Var.requestLayout();
                break;
            default:
                mw5Var.e.T1 = null;
                mw5Var.a = false;
                break;
        }
    }
}
