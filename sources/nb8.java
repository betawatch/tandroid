// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nb8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pb8 b;

    public /* synthetic */ nb8(pb8 pb8Var, byte b) {
        this.a = b;
        this.b = pb8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pb8 pb8Var = this.b;
        switch (b) {
            case 0:
                pb8Var.s = null;
                break;
            default:
                pb8Var.w = null;
                break;
        }
    }
}
