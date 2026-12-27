// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;

    public /* synthetic */ hc8(sc8 sc8Var, byte b) {
        this.a = b;
        this.b = sc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.H1 = 0.0f;
                sc8Var.F1.setAlpha(1.0f);
                sc8Var.F1.setVisibility(8);
                sc8Var.F1.k();
                break;
            case 1:
                sc8Var.Z1.setTranslationY(0.0f);
                break;
            default:
                sc8Var.c2 = false;
                sc8Var.Z1.setTranslationY(0.0f);
                sc8Var.n0();
                break;
        }
    }
}
