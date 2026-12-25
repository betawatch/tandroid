// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class br3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr3 b;

    public /* synthetic */ br3(cr3 cr3Var, byte b) {
        this.a = b;
        this.b = cr3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cr3 cr3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = cr3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == cr3Var.e) {
                    cr3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = cr3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == cr3Var.e) {
                    cr3Var.e = null;
                    break;
                }
                break;
        }
    }
}
