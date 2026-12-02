// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class cc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ed5 b;

    public /* synthetic */ cc5(ed5 ed5Var, byte b) {
        this.a = b;
        this.b = ed5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ed5 ed5Var = this.b;
        switch (b) {
            case 0:
                ed5Var.K1.setVisibility(4);
                ed5Var.L1.setVisibility(4);
                ed5Var.J1.setVisibility(4);
                break;
            default:
                ed5Var.W1 = null;
                break;
        }
    }
}
