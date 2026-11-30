// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class tz7 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w79 b;

    public /* synthetic */ tz7(w79 w79Var, byte b) {
        this.a = b;
        this.b = w79Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        w79 w79Var = this.b;
        switch (b) {
            case 0:
                hl.C2(w79Var);
                break;
            case 1:
                super.onAnimationEnd(animator);
                w79Var.M0.e();
                break;
            default:
                super.onAnimationEnd(animator);
                w79Var.R = null;
                w79Var.o0 = 0.0f;
                w79Var.m0 = null;
                w79Var.invalidate();
                break;
        }
    }
}
