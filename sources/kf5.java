// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class kf5 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lh5 b;
    public final /* synthetic */ mg5 c;

    public /* synthetic */ kf5(mg5 mg5Var, lh5 lh5Var, byte b) {
        this.a = b;
        this.c = mg5Var;
        this.b = lh5Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        mg5 mg5Var = this.c;
        lh5 lh5Var = this.b;
        switch (b) {
            case 0:
                if (lh5Var.getParent() != null) {
                    mg5Var.b.removeView(lh5Var);
                    break;
                }
                break;
            default:
                if (lh5Var.getParent() != null) {
                    mg5Var.b.removeView(lh5Var);
                    break;
                }
                break;
        }
    }
}
