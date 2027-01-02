// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class e08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o59 b;

    public /* synthetic */ e08(o59 o59Var, byte b) {
        this.a = b;
        this.b = o59Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        o59 o59Var = this.b;
        switch (b) {
            case 0:
                pm.F2(o59Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                o59Var.P0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                o59Var.U = null;
                o59Var.r0 = 0.0f;
                o59Var.p0 = null;
                o59Var.invalidate();
                break;
        }
    }
}
