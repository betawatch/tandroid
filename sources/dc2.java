// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dc2 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ec2 b;

    public /* synthetic */ dc2(ec2 ec2Var, byte b) {
        this.a = b;
        this.b = ec2Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        switch (this.a) {
            case 0:
                this.b.U = null;
                break;
            default:
                super.onAnimationCancel(animator);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ec2 ec2Var = this.b;
        switch (b) {
            case 0:
                if (ec2Var.U == animator) {
                    ec2Var.getSubtitleTextView().setVisibility(4);
                    ec2Var.U = null;
                    break;
                }
                break;
            default:
                ec2Var.U = null;
                break;
        }
    }
}
