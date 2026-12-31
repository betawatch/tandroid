// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class v28 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g38 b;

    public /* synthetic */ v28(g38 g38Var, byte b) {
        this.a = b;
        this.b = g38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        g38 g38Var = this.b;
        switch (b) {
            case 0:
                g38Var.H1 = 0.0f;
                g38Var.F1.setAlpha(1.0f);
                g38Var.F1.setVisibility(8);
                g38Var.F1.k();
                break;
            case 1:
                g38Var.Z1.setTranslationY(0.0f);
                break;
            default:
                g38Var.c2 = false;
                g38Var.Z1.setTranslationY(0.0f);
                g38Var.n0();
                break;
        }
    }
}
