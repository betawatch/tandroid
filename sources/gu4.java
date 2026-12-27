// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class gu4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu4 b;

    public /* synthetic */ gu4(mu4 mu4Var, byte b) {
        this.a = b;
        this.b = mu4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mu4 mu4Var = this.b;
        switch (b) {
            case 0:
                mu4Var.a.c(false, true);
                break;
            default:
                mu4Var.z = null;
                break;
        }
    }
}
