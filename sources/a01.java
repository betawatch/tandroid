// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class a01 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h01 b;

    public /* synthetic */ a01(h01 h01Var, byte b) {
        this.a = b;
        this.b = h01Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = h01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h01Var.B0 = null;
                    h01Var.C0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = h01Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    h01Var.B0 = null;
                    h01Var.C0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        h01 h01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = h01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    h01Var.B0 = null;
                    h01Var.C0 = (byte) 0;
                    h01Var.i0();
                    c01 c01Var = h01Var.A0;
                    if (c01Var != null) {
                        c01Var.a();
                    }
                    if (h01Var.M) {
                        h01Var.c.setLayerType(0, null);
                    }
                    if (h01Var.Y) {
                        WindowManager.LayoutParams attributes = h01Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        h01Var.getWindow().setAttributes(attributes);
                    }
                }
                if (h01Var.M0) {
                    v28.e().k(v28.m1, 512);
                }
                h01Var.N0.e();
                break;
            default:
                AnimatorSet animatorSet2 = h01Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    h01Var.B0 = null;
                    h01Var.C0 = (byte) 0;
                    cn.g3(new pu0(this, (byte) 9));
                }
                v28.e().k(v28.m1, 512);
                break;
        }
    }
}
