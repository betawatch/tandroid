// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gw4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jw4 b;

    public /* synthetic */ gw4(jw4 jw4Var, byte b) {
        this.a = b;
        this.b = jw4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jw4 jw4Var = this.b;
        switch (b) {
            case 0:
                super.onAnimationEnd(animator);
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                break;
            case 1:
                super.onAnimationEnd(animator);
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                break;
            case 2:
                super.onAnimationEnd(animator);
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                break;
            default:
                super.onAnimationEnd(animator);
                jw4Var.b.d = 0.0f;
                jw4Var.e0 = null;
                jw4Var.j(jw4Var.M);
                break;
        }
    }
}
