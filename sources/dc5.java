// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class dc5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fd5 b;

    public /* synthetic */ dc5(fd5 fd5Var, byte b) {
        this.a = b;
        this.b = fd5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        fd5 fd5Var = this.b;
        switch (b) {
            case 0:
                fd5Var.K1.setVisibility(4);
                fd5Var.L1.setVisibility(4);
                fd5Var.J1.setVisibility(4);
                break;
            default:
                fd5Var.W1 = null;
                break;
        }
    }
}
