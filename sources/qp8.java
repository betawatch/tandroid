// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qp8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xp8 b;

    public /* synthetic */ qp8(xp8 xp8Var, byte b) {
        this.a = b;
        this.b = xp8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xp8 xp8Var = this.b;
        switch (b) {
            case 0:
                xp8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                xp8Var.S.setTranslationY(0.0f);
                break;
            default:
                xp8Var.S.setTranslationY(0.0f);
                xp8Var.n0();
                break;
        }
    }
}
