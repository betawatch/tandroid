// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class iq4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oq4 b;

    public /* synthetic */ iq4(oq4 oq4Var, byte b) {
        this.a = b;
        this.b = oq4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        oq4 oq4Var = this.b;
        switch (b) {
            case 0:
                oq4Var.a.c(false, true);
                break;
            default:
                oq4Var.z = null;
                break;
        }
    }
}
