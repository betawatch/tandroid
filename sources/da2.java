// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class da2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ va2 b;

    public /* synthetic */ da2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.T.setTranslationY(0.0f);
                break;
            case 1:
                va2Var.T.setTranslationY(0.0f);
                break;
            default:
                va2Var.u1 = false;
                va2Var.T.setTranslationY(0.0f);
                va2Var.o0();
                break;
        }
    }
}
