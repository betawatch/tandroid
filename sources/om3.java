// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class om3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pm3 b;

    public /* synthetic */ om3(pm3 pm3Var, byte b) {
        this.a = b;
        this.b = pm3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pm3 pm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = pm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == pm3Var.e) {
                    pm3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = pm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == pm3Var.e) {
                    pm3Var.e = null;
                    break;
                }
                break;
        }
    }
}
