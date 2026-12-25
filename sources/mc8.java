// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class mc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xc8 b;

    public /* synthetic */ mc8(xc8 xc8Var, byte b) {
        this.a = b;
        this.b = xc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xc8 xc8Var = this.b;
        switch (b) {
            case 0:
                xc8Var.H1 = 0.0f;
                xc8Var.F1.setAlpha(1.0f);
                xc8Var.F1.setVisibility(8);
                xc8Var.F1.k();
                break;
            case 1:
                xc8Var.Z1.setTranslationY(0.0f);
                break;
            default:
                xc8Var.c2 = false;
                xc8Var.Z1.setTranslationY(0.0f);
                xc8Var.n0();
                break;
        }
    }
}
