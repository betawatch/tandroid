// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ly0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sy0 b;

    public /* synthetic */ ly0(sy0 sy0Var, byte b) {
        this.a = b;
        this.b = sy0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = sy0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    sy0Var.B0 = null;
                    sy0Var.C0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = sy0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sy0Var.B0 = null;
                    sy0Var.C0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        sy0 sy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = sy0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    sy0Var.B0 = null;
                    sy0Var.C0 = (byte) 0;
                    sy0Var.i0();
                    ny0 ny0Var = sy0Var.A0;
                    if (ny0Var != null) {
                        ny0Var.a();
                    }
                    if (sy0Var.M) {
                        sy0Var.c.setLayerType(0, null);
                    }
                    if (sy0Var.Y) {
                        WindowManager.LayoutParams attributes = sy0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        sy0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (sy0Var.M0) {
                    ws7.e().k(ws7.m1, 512);
                }
                sy0Var.N0.e();
                break;
            default:
                AnimatorSet animatorSet2 = sy0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    sy0Var.B0 = null;
                    sy0Var.C0 = (byte) 0;
                    pm.h3(new ct0(this, (byte) 9));
                }
                ws7.e().k(ws7.m1, 512);
                break;
        }
    }
}
