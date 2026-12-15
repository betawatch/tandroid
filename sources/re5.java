// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class re5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sf5 b;

    public /* synthetic */ re5(sf5 sf5Var, byte b) {
        this.a = b;
        this.b = sf5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sf5 sf5Var = this.b;
        switch (b) {
            case 0:
                sf5Var.K1.setVisibility(4);
                sf5Var.L1.setVisibility(4);
                sf5Var.J1.setVisibility(4);
                break;
            default:
                sf5Var.W1 = null;
                break;
        }
    }
}
