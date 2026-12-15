// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ e52 b;

    public nk4(e52 e52Var) {
        this.b = e52Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        e52 e52Var = this.b;
        switch (b) {
            case 0:
                ((yk4) e52Var.d).m0.e();
                break;
            default:
                qo4 qo4Var = e52Var.b;
                qo4Var.setAlpha(1.0f);
                pg9.w0(qo4Var);
                ((yk4) e52Var.d).b.removeView(qo4Var);
                break;
        }
    }

    public nk4(e52 e52Var, pg9 pg9Var) {
        this.b = e52Var;
    }
}
