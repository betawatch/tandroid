// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jp4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ b72 b;

    public jp4(b72 b72Var) {
        this.b = b72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b72 b72Var = this.b;
        switch (b) {
            case 0:
                ((vp4) b72Var.d).p0.e();
                break;
            default:
                nt4 nt4Var = b72Var.b;
                nt4Var.setAlpha(1.0f);
                go9.w0(nt4Var);
                ((vp4) b72Var.d).b.removeView(nt4Var);
                break;
        }
    }

    public jp4(b72 b72Var, go9 go9Var) {
        this.b = b72Var;
    }
}
