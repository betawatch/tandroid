// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class dx8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kx8 b;

    public /* synthetic */ dx8(kx8 kx8Var, byte b) {
        this.a = b;
        this.b = kx8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        kx8 kx8Var = this.b;
        switch (b) {
            case 0:
                kx8Var.V.setTranslationY(0.0f);
                break;
            case 1:
                kx8Var.V.setTranslationY(0.0f);
                break;
            default:
                kx8Var.V.setTranslationY(0.0f);
                kx8Var.u0();
                break;
        }
    }
}
