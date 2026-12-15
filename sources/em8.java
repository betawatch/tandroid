// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class em8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ em8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                fm8Var.a.n.setVisibility(8);
                break;
            default:
                fm8Var.a.h.setVisibility(8);
                break;
        }
    }
}
