// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.view.WindowManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cz0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jz0 b;

    public /* synthetic */ cz0(jz0 jz0Var, byte b) {
        this.a = b;
        this.b = jz0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        byte b = this.a;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    break;
                }
                break;
            default:
                AnimatorSet animatorSet2 = jz0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    break;
                }
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        jz0 jz0Var = this.b;
        switch (b) {
            case 0:
                AnimatorSet animatorSet = jz0Var.B0;
                if (animatorSet != null && animatorSet.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    jz0Var.h0();
                    ez0 ez0Var = jz0Var.A0;
                    if (ez0Var != null) {
                        ez0Var.a();
                    }
                    if (jz0Var.M) {
                        jz0Var.c.setLayerType(0, null);
                    }
                    if (jz0Var.Y) {
                        WindowManager.LayoutParams attributes = jz0Var.getWindow().getAttributes();
                        attributes.flags &= -1025;
                        jz0Var.getWindow().setAttributes(attributes);
                    }
                }
                if (jz0Var.M0) {
                    v18.e().k(v18.m1, 512);
                }
                jz0Var.N0.e();
                break;
            default:
                AnimatorSet animatorSet2 = jz0Var.B0;
                if (animatorSet2 != null && animatorSet2.equals(animator)) {
                    jz0Var.B0 = null;
                    jz0Var.C0 = (byte) 0;
                    cm.f3(new rt0(this, (byte) 7));
                }
                v18.e().k(v18.m1, 512);
                break;
        }
    }
}
