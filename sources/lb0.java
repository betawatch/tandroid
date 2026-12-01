// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class lb0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yb0 b;

    public /* synthetic */ lb0(yb0 yb0Var, byte b) {
        this.a = b;
        this.b = yb0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        yb0 yb0Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                yb0Var.f = false;
                break;
            default:
                yb0Var.m0(false, yb0Var.G ? 1.0f : 0.0f);
                yb0Var.G = false;
                break;
        }
    }
}
