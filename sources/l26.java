// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class l26 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u26 b;

    public /* synthetic */ l26(u26 u26Var, byte b) {
        this.a = b;
        this.b = u26Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        u26 u26Var = this.b;
        switch (b) {
            case 0:
                u26Var.d2.setTranslationY(0.0f);
                break;
            default:
                u26Var.g2 = false;
                u26Var.d2.setTranslationY(0.0f);
                u26Var.l0();
                break;
        }
    }
}
