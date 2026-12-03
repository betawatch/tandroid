// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class iw9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow9 b;

    public /* synthetic */ iw9(ow9 ow9Var, byte b) {
        this.a = b;
        this.b = ow9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ow9 ow9Var = this.b;
        switch (b) {
            case 0:
                ow9Var.Y = null;
                break;
            case 1:
                ow9Var.V = null;
                break;
            default:
                ow9Var.p0 = null;
                break;
        }
    }
}
