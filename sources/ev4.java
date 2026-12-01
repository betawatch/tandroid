// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ev4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hv4 b;

    public /* synthetic */ ev4(hv4 hv4Var, byte b) {
        this.a = b;
        this.b = hv4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hv4 hv4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                hv4Var.b.d = 0.0f;
                hv4Var.e0 = null;
                hv4Var.j(hv4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                hv4Var.b.d = 0.0f;
                hv4Var.e0 = null;
                hv4Var.j(hv4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                hv4Var.b.d = 0.0f;
                hv4Var.e0 = null;
                hv4Var.j(hv4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                hv4Var.b.d = 0.0f;
                hv4Var.e0 = null;
                hv4Var.j(hv4Var.M);
                break;
        }
    }
}
