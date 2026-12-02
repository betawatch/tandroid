// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class dy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky0 b;

    public /* synthetic */ dy0(ky0 ky0Var, byte b) {
        this.a = b;
        this.b = ky0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ky0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = ky0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ky0 ky0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = ky0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    ky0Var.i0();
                    fy0 fy0Var = ky0Var.x0;
                    if (fy0Var != null) {
                        fy0Var.a();
                    }
                    if (ky0Var.J) {
                        ky0Var.c.setLayerType(0, null);
                    }
                    if (ky0Var.V) {
                        WindowManager.LayoutParams attributes = ky0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        ky0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (ky0Var.J0) {
                    es7.e().k(100, 512);
                }
                ky0Var.K0.e();
                break;
            default:
                AnimatorSet animatorSet2 = ky0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    ky0Var.y0 = null;
                    ky0Var.z0 = (byte) 0;
                    ol.d3(new ss0(this, (byte) 7));
                }
                es7.e().k(100, 512);
                break;
        }
    }
}
