// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r42 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ s42 b;

    public r42(s42 s42Var) {
        this.b = s42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                ((u42) s42Var.d).V.e();
                break;
            default:
                xl4 xl4Var = s42Var.b;
                xl4Var.setAlpha(1.0f);
                ia9.w0(xl4Var);
                ((u42) s42Var.d).Y.r.removeView(xl4Var);
                break;
        }
    }

    public r42(s42 s42Var, ia9 ia9Var) {
        this.b = s42Var;
    }
}
