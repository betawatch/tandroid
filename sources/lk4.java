// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class lk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ e52 b;

    public lk4(e52 e52Var) {
        this.b = e52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e52 e52Var = this.b;
        switch (b) {
            case 0:
                ((wk4) e52Var.d).m0.e();
                break;
            default:
                oo4 oo4Var = e52Var.b;
                oo4Var.setAlpha(1.0f);
                mg9.w0(oo4Var);
                ((wk4) e52Var.d).b.removeView(oo4Var);
                break;
        }
    }

    public lk4(e52 e52Var, mg9 mg9Var) {
        this.b = e52Var;
    }
}
