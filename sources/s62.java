// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s62 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i72 b;

    public /* synthetic */ s62(i72 i72Var, byte b) {
        this.a = b;
        this.b = i72Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i72 i72Var = this.b;
        switch (b) {
            case 0:
                i72Var.T.setTranslationY(0.0f);
                break;
            case 1:
                i72Var.T.setTranslationY(0.0f);
                break;
            default:
                i72Var.u1 = false;
                i72Var.T.setTranslationY(0.0f);
                i72Var.o0();
                break;
        }
    }
}
