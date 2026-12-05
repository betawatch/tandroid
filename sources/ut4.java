// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ut4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vt4 b;

    public /* synthetic */ ut4(vt4 vt4Var, byte b) {
        this.a = b;
        this.b = vt4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vt4 vt4Var = this.b;
        switch (b) {
            case 0:
                rt7.f(vt4Var.r.a).j(vt4Var.f);
                vt4Var.requestLayout();
                break;
            default:
                vt4Var.d = null;
                vt4Var.a = null;
                vt4Var.b = false;
                break;
        }
    }
}
