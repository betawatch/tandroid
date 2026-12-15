// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class gq8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nq8 b;

    public /* synthetic */ gq8(nq8 nq8Var, byte b) {
        this.a = b;
        this.b = nq8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        nq8 nq8Var = this.b;
        switch (b) {
            case 0:
                nq8Var.S.setTranslationY(0.0f);
                break;
            case 1:
                nq8Var.S.setTranslationY(0.0f);
                break;
            default:
                nq8Var.S.setTranslationY(0.0f);
                nq8Var.o0();
                break;
        }
    }
}
