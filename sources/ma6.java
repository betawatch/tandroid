// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ma6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ na6 b;
    public final /* synthetic */ oa6 c;

    public /* synthetic */ ma6(oa6 oa6Var, na6 na6Var, byte b) {
        this.a = b;
        this.c = oa6Var;
        this.b = na6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oa6 oa6Var = this.c;
        na6 na6Var = this.b;
        switch (b) {
            case 0:
                na6Var.f = null;
                oa6Var.a();
                break;
            default:
                na6Var.f = null;
                oa6Var.a();
                break;
        }
    }
}
