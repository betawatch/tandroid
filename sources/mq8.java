// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class mq8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq8 b;

    public /* synthetic */ mq8(tq8 tq8Var, byte b) {
        this.a = b;
        this.b = tq8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        tq8 tq8Var = this.b;
        switch (b) {
            case 0:
                tq8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                tq8Var.S.setTranslationY(0.0f);
                break;
            default:
                tq8Var.S.setTranslationY(0.0f);
                tq8Var.o0();
                break;
        }
    }
}
