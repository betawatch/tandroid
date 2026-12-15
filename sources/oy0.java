// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vy0 b;

    public /* synthetic */ oy0(vy0 vy0Var, byte b) {
        this.a = b;
        this.b = vy0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = vy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = vy0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        vy0 vy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = vy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    vy0Var.i0();
                    qy0 qy0Var = vy0Var.x0;
                    if (qy0Var != null) {
                        qy0Var.a();
                    }
                    if (vy0Var.J) {
                        vy0Var.c.setLayerType(0, null);
                    }
                    if (vy0Var.V) {
                        WindowManager.LayoutParams attributes = vy0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        vy0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (vy0Var.J0) {
                    uv7.e().k(uv7.m1, 512);
                }
                vy0Var.K0.e();
                break;
            default:
                AnimatorSet animatorSet2 = vy0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    vy0Var.y0 = null;
                    vy0Var.z0 = (byte) 0;
                    bm.f3(new ct0(this, (byte) 8));
                }
                uv7.e().k(uv7.m1, 512);
                break;
        }
    }
}
