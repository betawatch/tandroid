// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class eo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ io4 b;

    public /* synthetic */ eo4(io4 io4Var, byte b) {
        this.a = b;
        this.b = io4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                or7.f(dgc.t0).d(new lj4(this, (byte) 7));
                break;
            default:
                or7.f(dgc.t0).d(new lj4(this, (byte) 8));
                break;
        }
    }
}
