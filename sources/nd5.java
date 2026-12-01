// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nd5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd5 b;

    public /* synthetic */ nd5(sd5 sd5Var, byte b) {
        this.a = b;
        this.b = sd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sd5 sd5Var = this.b;
        switch (b) {
            case 0:
                sd5Var.b.setVisibility(8);
                sd5Var.F = false;
                sd5Var.G = 0.0f;
                break;
            default:
                sd5Var.e.setVisibility(8);
                break;
        }
    }
}
