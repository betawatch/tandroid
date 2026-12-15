// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class da6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ea6 b;
    public final /* synthetic */ fa6 c;

    public /* synthetic */ da6(fa6 fa6Var, ea6 ea6Var, byte b) {
        this.a = b;
        this.c = fa6Var;
        this.b = ea6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fa6 fa6Var = this.c;
        ea6 ea6Var = this.b;
        switch (b) {
            case 0:
                ea6Var.f = null;
                fa6Var.a();
                break;
            default:
                ea6Var.f = null;
                fa6Var.a();
                break;
        }
    }
}
