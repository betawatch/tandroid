// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class k56 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t56 b;

    public /* synthetic */ k56(t56 t56Var, byte b) {
        this.a = b;
        this.b = t56Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        t56 t56Var = this.b;
        switch (b) {
            case 0:
                t56Var.O1.setTranslationY(0.0f);
                break;
            default:
                t56Var.R1 = false;
                t56Var.O1.setTranslationY(0.0f);
                t56Var.d0();
                break;
        }
    }
}
