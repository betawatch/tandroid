// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cl3 b;

    public /* synthetic */ bl3(cl3 cl3Var, byte b) {
        this.a = b;
        this.b = cl3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        cl3 cl3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = cl3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == cl3Var.e) {
                    cl3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = cl3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == cl3Var.e) {
                    cl3Var.e = null;
                    break;
                }
                break;
        }
    }
}
