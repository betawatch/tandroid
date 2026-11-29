// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class th4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ s42 b;

    public th4(s42 s42Var) {
        this.b = s42Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s42 s42Var = this.b;
        switch (b) {
            case 0:
                ((fi4) s42Var.d).m0.e();
                break;
            default:
                xl4 xl4Var = s42Var.b;
                xl4Var.setAlpha(1.0f);
                ia9.w0(xl4Var);
                ((fi4) s42Var.d).b.removeView(xl4Var);
                break;
        }
    }

    public th4(s42 s42Var, ia9 ia9Var) {
        this.b = s42Var;
    }
}
