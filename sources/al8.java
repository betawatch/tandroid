// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class al8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hl8 b;

    public /* synthetic */ al8(hl8 hl8Var, byte b) {
        this.a = b;
        this.b = hl8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        hl8 hl8Var = this.b;
        switch (b) {
            case 0:
                hl8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                hl8Var.S.setTranslationY(0.0f);
                break;
            default:
                hl8Var.S.setTranslationY(0.0f);
                hl8Var.m0();
                break;
        }
    }
}
