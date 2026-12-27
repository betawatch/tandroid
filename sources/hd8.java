// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hd8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sd8 b;

    public /* synthetic */ hd8(sd8 sd8Var, byte b) {
        this.a = b;
        this.b = sd8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sd8 sd8Var = this.b;
        switch (b) {
            case 0:
                sd8Var.H1 = 0.0f;
                sd8Var.F1.setAlpha(1.0f);
                sd8Var.F1.setVisibility(8);
                sd8Var.F1.k();
                break;
            case 1:
                sd8Var.Z1.setTranslationY(0.0f);
                break;
            default:
                sd8Var.c2 = false;
                sd8Var.Z1.setTranslationY(0.0f);
                sd8Var.n0();
                break;
        }
    }
}
