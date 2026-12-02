// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class oc8 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rc8 b;

    public /* synthetic */ oc8(rc8 rc8Var, byte b) {
        this.a = b;
        this.b = rc8Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        rc8 rc8Var = this.b;
        switch (b) {
            case 0:
                rc8Var.s1 = null;
                break;
            default:
                rc8Var.t1 = null;
                break;
        }
    }
}
