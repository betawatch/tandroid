// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class q62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h72 b;

    public /* synthetic */ q62(h72 h72Var, byte b) {
        this.a = b;
        this.b = h72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h72 h72Var = this.b;
        switch (b) {
            case 0:
                h72Var.F.setTranslationY(0.0f);
                break;
            case 1:
                h72Var.F.setTranslationY(0.0f);
                break;
            default:
                h72Var.g1 = false;
                h72Var.F.setTranslationY(0.0f);
                h72Var.a0();
                break;
        }
    }
}
