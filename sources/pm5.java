// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pm5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tm5 b;

    public /* synthetic */ pm5(tm5 tm5Var, byte b) {
        this.a = b;
        this.b = tm5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tm5 tm5Var = this.b;
        switch (b) {
            case 0:
                tm5Var.d = null;
                ub5 ub5Var = new ub5(this, (byte) 13);
                tm5Var.e = ub5Var;
                bm.g3(ub5Var, tm5Var.w);
                break;
            default:
                tm5Var.setVisibility(4);
                tm5Var.c = null;
                tm5Var.d = null;
                break;
        }
    }
}
