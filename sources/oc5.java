// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class oc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tc5 b;

    public /* synthetic */ oc5(tc5 tc5Var, byte b) {
        this.a = b;
        this.b = tc5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tc5 tc5Var = this.b;
        switch (b) {
            case 0:
                tc5Var.b.setVisibility(8);
                tc5Var.F = false;
                tc5Var.G = 0.0f;
                break;
            default:
                tc5Var.e.setVisibility(8);
                break;
        }
    }
}
