// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class qn4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn4 b;

    public /* synthetic */ qn4(xn4 xn4Var, byte b) {
        this.a = b;
        this.b = xn4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xn4 xn4Var = this.b;
        switch (b) {
            case 0:
                xn4Var.a.c(false, true);
                break;
            default:
                xn4Var.y = null;
                break;
        }
    }
}
