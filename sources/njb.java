// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class njb extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ djb b;

    public /* synthetic */ njb(djb djbVar, byte b) {
        this.a = b;
        this.b = djbVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        djb djbVar = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                ujb ujbVar = djbVar.b;
                il9 il9Var = ujbVar.u1;
                if (il9Var != null) {
                    il9Var.b();
                    ujbVar.w.removeView(ujbVar.u1);
                }
                ujbVar.u1 = null;
                ujbVar.U();
                break;
            default:
                super.onAnimationEnd(animator);
                il9 il9Var2 = djbVar.b.u1;
                if (il9Var2 != null) {
                    il9Var2.a(true);
                    break;
                }
                break;
        }
    }
}
