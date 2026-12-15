// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ou4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pu4 b;

    public /* synthetic */ ou4(pu4 pu4Var, byte b) {
        this.a = b;
        this.b = pu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pu4 pu4Var = this.b;
        switch (b) {
            case 0:
                ov7.f(pu4Var.r.a).j(pu4Var.f);
                pu4Var.requestLayout();
                break;
            default:
                pu4Var.d = null;
                pu4Var.a = null;
                pu4Var.b = false;
                break;
        }
    }
}
