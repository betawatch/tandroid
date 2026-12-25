// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class oz4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz4 b;

    public /* synthetic */ oz4(pz4 pz4Var, byte b) {
        this.a = b;
        this.b = pz4Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        pz4 pz4Var = this.b;
        switch (b) {
            case 0:
                v28.f(pz4Var.r.a).j(pz4Var.f);
                pz4Var.requestLayout();
                break;
            default:
                pz4Var.d = null;
                pz4Var.a = null;
                pz4Var.b = false;
                break;
        }
    }
}
