// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hp4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lp4 b;

    public /* synthetic */ hp4(lp4 lp4Var, byte b) {
        this.a = b;
        this.b = lp4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                rt7.f(nic.t0).d(new qk4(this, (byte) 7));
                break;
            default:
                rt7.f(nic.t0).d(new qk4(this, (byte) 8));
                break;
        }
    }
}
