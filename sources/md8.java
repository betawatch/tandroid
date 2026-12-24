// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class md8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xd8 b;

    public /* synthetic */ md8(xd8 xd8Var, byte b) {
        this.a = b;
        this.b = xd8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xd8 xd8Var = this.b;
        switch (b) {
            case 0:
                xd8Var.H1 = 0.0f;
                xd8Var.F1.setAlpha(1.0f);
                xd8Var.F1.setVisibility(8);
                xd8Var.F1.k();
                break;
            case 1:
                xd8Var.Z1.setTranslationY(0.0f);
                break;
            default:
                xd8Var.c2 = false;
                xd8Var.Z1.setTranslationY(0.0f);
                xd8Var.n0();
                break;
        }
    }
}
