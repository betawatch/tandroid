// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a72 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ b72 b;

    public a72(b72 b72Var) {
        this.b = b72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b72 b72Var = this.b;
        switch (b) {
            case 0:
                ((d72) b72Var.d).Y.e();
                break;
            default:
                nt4 nt4Var = b72Var.b;
                nt4Var.setAlpha(1.0f);
                go9.w0(nt4Var);
                ((d72) b72Var.d).b0.N.removeView(nt4Var);
                break;
        }
    }

    public a72(b72 b72Var, go9 go9Var) {
        this.b = b72Var;
    }
}
