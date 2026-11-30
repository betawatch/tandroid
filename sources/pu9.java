// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pu9 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vu9 b;

    public /* synthetic */ pu9(vu9 vu9Var, byte b) {
        this.a = b;
        this.b = vu9Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vu9 vu9Var = this.b;
        switch (b) {
            case 0:
                vu9Var.Y = null;
                break;
            case 1:
                vu9Var.V = null;
                break;
            default:
                vu9Var.p0 = null;
                break;
        }
    }
}
