// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class bh8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dh8 b;

    public /* synthetic */ bh8(dh8 dh8Var, byte b) {
        this.a = b;
        this.b = dh8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dh8 dh8Var = this.b;
        switch (b) {
            case 0:
                dh8Var.s = null;
                break;
            default:
                dh8Var.w = null;
                break;
        }
    }
}
