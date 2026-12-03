// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pm3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qm3 b;

    public /* synthetic */ pm3(qm3 qm3Var, byte b) {
        this.a = b;
        this.b = qm3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qm3 qm3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = qm3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == qm3Var.e) {
                    qm3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = qm3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == qm3Var.e) {
                    qm3Var.e = null;
                    break;
                }
                break;
        }
    }
}
