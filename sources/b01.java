// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b01 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i01 b;

    public /* synthetic */ b01(i01 i01Var, byte b) {
        this.a = b;
        this.b = i01Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = i01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = i01Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        i01 i01Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = i01Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    i01Var.i0();
                    d01 d01Var = i01Var.A0;
                    if (d01Var != null) {
                        d01Var.a();
                    }
                    if (i01Var.M) {
                        i01Var.c.setLayerType(0, null);
                    }
                    if (i01Var.Y) {
                        WindowManager.LayoutParams attributes = i01Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        i01Var.getWindow().setAttributes(attributes);
                    }
                }
                if (i01Var.M0) {
                    j38.e().k(j38.m1, 512);
                }
                i01Var.N0.e();
                break;
            default:
                AnimatorSet animatorSet2 = i01Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    i01Var.B0 = null;
                    i01Var.C0 = (byte) 0;
                    cn.g3(new qu0(this, (byte) 9));
                }
                j38.e().k(j38.m1, 512);
                break;
        }
    }
}
