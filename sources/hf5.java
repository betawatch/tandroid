// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mg5 b;

    public /* synthetic */ hf5(mg5 mg5Var, byte b) {
        this.a = b;
        this.b = mg5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mg5 mg5Var = this.b;
        switch (b) {
            case 0:
                mg5Var.P2 = null;
                break;
            case 1:
                mg5Var.N1.setVisibility(4);
                mg5Var.O1.setVisibility(4);
                mg5Var.M1.setVisibility(4);
                break;
            default:
                mg5Var.Z1 = null;
                break;
        }
    }
}
