// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class qg8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sg8 b;

    public /* synthetic */ qg8(sg8 sg8Var, byte b) {
        this.a = b;
        this.b = sg8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sg8 sg8Var = this.b;
        switch (b) {
            case 0:
                sg8Var.s = null;
                break;
            default:
                sg8Var.w = null;
                break;
        }
    }
}
