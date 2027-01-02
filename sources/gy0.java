// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class gy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ gy0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ny0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ny0Var.B0 = null;
                    ny0Var.C0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = ny0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ny0Var.B0 = null;
                    ny0Var.C0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ny0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ny0Var.B0 = null;
                    ny0Var.C0 = (byte) 0;
                    ny0Var.j0();
                    iy0 iy0Var = ny0Var.A0;
                    if (iy0Var != null) {
                        iy0Var.a();
                    }
                    if (ny0Var.M) {
                        ny0Var.c.setLayerType(0, null);
                    }
                    if (ny0Var.Y) {
                        WindowManager.LayoutParams attributes = ny0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        ny0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (ny0Var.M0) {
                    jq7.e().k(jq7.m1, 512);
                }
                ny0Var.N0.e();
                break;
            default:
                AnimatorSet animatorSet2 = ny0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ny0Var.B0 = null;
                    ny0Var.C0 = (byte) 0;
                    pm.h3(new zs0(this, (byte) 9));
                }
                jq7.e().k(jq7.m1, 512);
                break;
        }
    }
}
