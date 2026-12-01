// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
