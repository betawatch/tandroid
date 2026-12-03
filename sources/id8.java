// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class id8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kd8 b;

    public /* synthetic */ id8(kd8 kd8Var, byte b) {
        this.a = b;
        this.b = kd8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kd8 kd8Var = this.b;
        switch (b) {
            case 0:
                kd8Var.s = null;
                break;
            default:
                kd8Var.w = null;
                break;
        }
    }
}
