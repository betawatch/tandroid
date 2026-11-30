// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class dl3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ el3 b;

    public /* synthetic */ dl3(el3 el3Var, byte b) {
        this.a = b;
        this.b = el3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        el3 el3Var = this.b;
        switch (b) {
            case 0:
                Runnable runnable = el3Var.b;
                if (runnable != null) {
                    runnable.run();
                }
                if (animator == el3Var.e) {
                    el3Var.e = null;
                    break;
                }
                break;
            default:
                Runnable runnable2 = el3Var.b;
                if (runnable2 != null) {
                    runnable2.run();
                }
                if (animator == el3Var.e) {
                    el3Var.e = null;
                    break;
                }
                break;
        }
    }
}
