// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class lo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ro4 b;

    public /* synthetic */ lo4(ro4 ro4Var, byte b) {
        this.a = b;
        this.b = ro4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ro4 ro4Var = this.b;
        switch (b) {
            case 0:
                ro4Var.a.c(false, true);
                break;
            default:
                ro4Var.y = null;
                break;
        }
    }
}
