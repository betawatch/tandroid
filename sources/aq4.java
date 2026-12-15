// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aq4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eq4 b;

    public /* synthetic */ aq4(eq4 eq4Var, byte b) {
        this.a = b;
        this.b = eq4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        switch (this.a) {
            case 0:
                ov7.f(wkc.t0).d(new il4(this, (byte) 7));
                break;
            default:
                ov7.f(wkc.t0).d(new il4(this, (byte) 8));
                break;
        }
    }
}
