// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class s06 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b16 b;

    public /* synthetic */ s06(b16 b16Var, byte b) {
        this.a = b;
        this.b = b16Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        b16 b16Var = this.b;
        switch (b) {
            case 0:
                b16Var.Z1.setTranslationY(0.0f);
                break;
            default:
                b16Var.c2 = false;
                b16Var.Z1.setTranslationY(0.0f);
                b16Var.j0();
                break;
        }
    }
}
