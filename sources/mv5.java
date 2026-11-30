// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mv5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nv5 b;

    public /* synthetic */ mv5(nv5 nv5Var, byte b) {
        this.a = b;
        this.b = nv5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nv5 nv5Var = this.b;
        switch (b) {
            case 0:
                nv5Var.e.X1 = null;
                nv5Var.requestLayout();
                break;
            default:
                nv5Var.e.X1 = null;
                nv5Var.a = false;
                break;
        }
    }
}
