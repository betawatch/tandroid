// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class sz5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tz5 b;

    public /* synthetic */ sz5(tz5 tz5Var, byte b) {
        this.a = b;
        this.b = tz5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tz5 tz5Var = this.b;
        switch (b) {
            case 0:
                tz5Var.e.T1 = null;
                tz5Var.requestLayout();
                break;
            default:
                tz5Var.e.T1 = null;
                tz5Var.a = false;
                break;
        }
    }
}
