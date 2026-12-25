// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pf2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dg2 b;

    public /* synthetic */ pf2(dg2 dg2Var, byte b) {
        this.a = b;
        this.b = dg2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        dg2 dg2Var = this.b;
        switch (b) {
            case 0:
                dg2Var.W5.O0 = true;
                dg2Var.invalidate();
                break;
            default:
                dg2Var.setSelectedBackgroundProgress(0.0f);
                break;
        }
    }
}
