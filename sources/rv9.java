// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class rv9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xv9 b;

    public /* synthetic */ rv9(xv9 xv9Var, byte b) {
        this.a = b;
        this.b = xv9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xv9 xv9Var = this.b;
        switch (b) {
            case 0:
                xv9Var.Y = null;
                break;
            case 1:
                xv9Var.V = null;
                break;
            default:
                xv9Var.p0 = null;
                break;
        }
    }
}
