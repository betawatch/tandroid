// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g58 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ md9 b;

    public /* synthetic */ g58(md9 md9Var, byte b) {
        this.a = b;
        this.b = md9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        md9 md9Var = this.b;
        switch (b) {
            case 0:
                bm.E2(md9Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                md9Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                md9Var.R = null;
                md9Var.o0 = 0.0f;
                md9Var.m0 = null;
                md9Var.invalidate();
                break;
        }
    }
}
