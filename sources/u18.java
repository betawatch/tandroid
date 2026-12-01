// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class u18 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v18 b;

    public /* synthetic */ u18(v18 v18Var, byte b) {
        this.a = b;
        this.b = v18Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.K = null;
                v18Var.f.f(new gg7(this, (byte) 20));
                break;
            default:
                v18Var.f.f(new gg7(this, (byte) 21));
                break;
        }
    }
}
