// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jy0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qy0 b;

    public /* synthetic */ jy0(qy0 qy0Var, byte b) {
        this.a = b;
        this.b = qy0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = qy0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        qy0 qy0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = qy0Var.y0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    qy0Var.i0();
                    ly0 ly0Var = qy0Var.x0;
                    if (ly0Var != null) {
                        ly0Var.a();
                    }
                    if (qy0Var.J) {
                        qy0Var.c.setLayerType(0, null);
                    }
                    if (qy0Var.V) {
                        WindowManager.LayoutParams attributes = qy0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        qy0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (qy0Var.J0) {
                    yt7.e().k(yt7.m1, 512);
                }
                qy0Var.K0.e();
                break;
            default:
                AnimatorSet animatorSet2 = qy0Var.y0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    qy0Var.y0 = null;
                    qy0Var.z0 = (byte) 0;
                    ul.e3(new ys0(this, (byte) 7));
                }
                yt7.e().k(yt7.m1, 512);
                break;
        }
    }
}
